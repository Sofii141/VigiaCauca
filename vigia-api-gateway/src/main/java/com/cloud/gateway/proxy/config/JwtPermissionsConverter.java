package com.vigia.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Convierte los claims del JWT de Auth0 en authorities de Spring Security.
 *
 * Roles del sistema Vigía Cauca:
 *   ROLE_ADMINISTRADOR → gestión total del sistema
 *   ROLE_OPERADOR      → registro y actualización de novedades
 *   ROLE_VISITANTE     → solo lectura de información pública
 */
@Component
public class JwtPermissionsConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    @Value("${auth0.audience}")
    private String audience;

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        Collection<GrantedAuthority> authorities = new ArrayList<>();

        // Claim personalizado en Auth0: "https://vigia-cauca.com/roles"
        String rolesClaim = audience + "/roles";
        Object claim = jwt.getClaims().get(rolesClaim);

        if (claim instanceof Collection<?> col) {
            List<GrantedAuthority> roleAuthorities = col.stream()
                    .map(Object::toString)
                    // Estandarizamos: "Administrador" → "ROLE_ADMINISTRADOR"
                    .map(roleName -> "ROLE_" + roleName.toUpperCase())
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());

            authorities.addAll(roleAuthorities);
        }

        return new JwtAuthenticationToken(jwt, authorities);
    }
}