package com.vigia.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoders;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;

/**
 * Configuración de seguridad del API Gateway de Vigía Cauca.
 *
 * Reglas de acceso por rol:
 *
 *   VISITANTE     → GET de novedades públicas y estadísticas públicas
 *   OPERADOR      → registrar, actualizar novedades (POST/PUT en novedades)
 *   ADMINISTRADOR → todo lo anterior + gestión de usuarios
 *
 * WebSocket (/ws/**) → permitido sin JWT en el handshake inicial.
 *   El microservicio de Novedades valida internamente quién se suscribe.
 */
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    private final JwtPermissionsConverter jwtPermissionsConverter;
    private final CorsConfig corsConfig;

    @Value("${AUTH0_ISSUER_URI}")
    private String issuer;

    public SecurityConfig(JwtPermissionsConverter jwtPermissionsConverter,
                          CorsConfig corsConfig) {
        this.jwtPermissionsConverter = jwtPermissionsConverter;
        this.corsConfig = corsConfig;
    }

    @Bean
    public ReactiveJwtDecoder jwtDecoder() {
        return ReactiveJwtDecoders.fromIssuerLocation(issuer);
    }

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        ReactiveJwtAuthenticationConverterAdapter reactiveAdapter =
                new ReactiveJwtAuthenticationConverterAdapter(jwtPermissionsConverter);

        http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .cors(cors -> cors.configurationSource(corsConfig.corsConfigurationSource()))
                .authorizeExchange(exchanges -> exchanges

                        // ── Preflight CORS ──────────────────────────────────────────
                        .pathMatchers(HttpMethod.OPTIONS).permitAll()

                        // ── WebSocket: handshake público ────────────────────────────
                        // El WS conecta al Microservicio de Novedades para tiempo real.
                        // Spring Gateway hace upgrade a WS automáticamente cuando
                        // detecta el header "Upgrade: websocket".
                        .pathMatchers(HttpMethod.GET, "/ws").permitAll()
                        .pathMatchers("/ws/**").permitAll()

                        // ── Rutas públicas de Usuarios ──────────────────────────────
                        .pathMatchers(HttpMethod.POST,
                                "/api/v1/usuarios/login").permitAll()

                        // ── Estadísticas: lectura pública ───────────────────────────
                        .pathMatchers(HttpMethod.GET,
                                "/api/v1/estadisticas/**").permitAll()

                        // ── Novedades: lectura pública ──────────────────────────────
                        .pathMatchers(HttpMethod.GET,
                                "/api/v1/novedades/**").permitAll()

                        // ── Novedades: solo OPERADOR y ADMINISTRADOR pueden escribir ─
                        .pathMatchers(HttpMethod.POST,
                                "/api/v1/novedades/**")
                        .hasAnyRole("OPERADOR", "ADMINISTRADOR")

                        .pathMatchers(HttpMethod.PUT,
                                "/api/v1/novedades/**")
                        .hasAnyRole("OPERADOR", "ADMINISTRADOR")

                        .pathMatchers(HttpMethod.DELETE,
                                "/api/v1/novedades/**")
                        .hasRole("ADMINISTRADOR")

                        // ── Usuarios: solo ADMINISTRADOR ────────────────────────────
                        .pathMatchers("/api/v1/usuarios/**")
                        .hasRole("ADMINISTRADOR")

                        // ── Todo lo demás: autenticado ──────────────────────────────
                        .anyExchange().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(reactiveAdapter))
                )
                .exceptionHandling(exceptions -> exceptions
                        .authenticationEntryPoint((exchange, ex) -> {
                            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                            return exchange.getResponse().setComplete();
                        })
                        .accessDeniedHandler((exchange, ex) -> {
                            exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                            return exchange.getResponse().setComplete();
                        })
                );

        return http.build();
    }
}