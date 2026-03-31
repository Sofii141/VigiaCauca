package com.vigia.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * Filtro global que extrae la identidad del usuario autenticado desde el JWT
 * e inyecta headers internos para que los microservicios de Vigía Cauca
 * puedan saber quién hace cada petición sin re-validar el token.
 *
 * Headers inyectados:
 *   X-User-Unique-Id  → sub del JWT (UUID de Auth0)
 *   X-User-Id         → hash del email (ID interno)
 *   X-User-Email      → email del operador/admin
 *   X-User-Role       → rol (Administrador, Operador, Visitante)
 */
@Component
public class GlobalIdentityFilter implements GlobalFilter, Ordered {

    @Value("${auth0.audience}")
    private String audience; // Ej: "https://vigia-cauca.com"

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        // Dejar pasar el handshake de WebSocket sin tocar nada
        // El WS lo usa el Microservicio de Novedades para tiempo real
        if (path.equals("/ws") || path.startsWith("/ws/")) {
            return chain.filter(exchange);
        }

        return ReactiveSecurityContextHolder.getContext()
                .map(SecurityContext::getAuthentication)
                .flatMap(authentication -> {

                    if (authentication.getPrincipal() instanceof Jwt jwt) {

                        // Email: primero busca con namespace de Auth0, luego el estándar
                        String emailKey = audience + "/email";
                        String email = jwt.getClaimAsString(emailKey);
                        if (email == null) {
                            email = jwt.getClaimAsString("email");
                        }

                        // Rol del usuario (claim personalizado en Auth0)
                        String rolesKey = audience + "/roles";
                        String role = "";
                        Object rolesClaim = jwt.getClaims().get(rolesKey);
                        if (rolesClaim instanceof java.util.Collection<?> col && !col.isEmpty()) {
                            role = col.iterator().next().toString(); // Tomamos el primer rol
                        }

                        String uniqueId = jwt.getSubject(); // sub de Auth0

                        if (email != null) {
                            Integer userId = Math.abs(email.hashCode());

                            ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                                    .header("X-User-Unique-Id", uniqueId)
                                    .header("X-User-Id", userId.toString())
                                    .header("X-User-Email", email)
                                    .header("X-User-Role", role)
                                    .build();

                            ServerWebExchange mutatedExchange = exchange.mutate()
                                    .request(mutatedRequest)
                                    .build();

                            return chain.filter(mutatedExchange);
                        }
                    }
                    return chain.filter(exchange);
                })
                .switchIfEmpty(chain.filter(exchange));
    }

    @Override
    public int getOrder() {
        // Después de seguridad, antes del enrutamiento
        return 1;
    }
}