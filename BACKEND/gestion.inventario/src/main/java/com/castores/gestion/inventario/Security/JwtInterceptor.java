package com.castores.gestion.inventario.Security;

import com.castores.gestion.inventario.exception.UnauthorizedException;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtService jwtService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            throw new UnauthorizedException("Token no proporcionado");
        }

        try {
            String token = header.substring(7);
            Claims claims = jwtService.getClaims(token);

            request.setAttribute("idRol", ((Number) claims.get("idrol")).intValue());
            request.setAttribute("idUsuario", ((Number) claims.get("idUsuario")).intValue());
            request.setAttribute("correo", claims.get("correo", String.class));
            request.setAttribute("nombre", claims.get("nombre", String.class));

            return true;
        } catch (Exception e) {
            throw new UnauthorizedException("Token inválido o expirado");
        }
    }
}
