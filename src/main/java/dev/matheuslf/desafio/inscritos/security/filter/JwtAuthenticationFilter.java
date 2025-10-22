package dev.matheuslf.desafio.inscritos.security.filter;

import dev.matheuslf.desafio.inscritos.security.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String path = request.getRequestURI();
        String method = request.getMethod();

        System.out.println("JwtAuthenticationFilter: " + method + " " + path);
        

        if (isPublicEndpoint(path, method)) {
            System.out.println("JwtAuthenticationFilter: Public endpoint, allowing access");
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("JwtAuthenticationFilter: Token not provided");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token not provided");
            return;
        }
        
        String token = authHeader.substring(7);
        if (!JwtUtil.validateToken(token)) {
            System.out.println("JwtAuthenticationFilter: Invalid Token");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid Token");
            return;
        }
        
        // CORREÇÃO CRÍTICA: Definir Authentication no SecurityContext
        String subject = JwtUtil.getSubject(token);
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
            subject, 
            null, 
            Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        System.out.println("JwtAuthenticationFilter: Valid token, user authenticated: " + subject);
        filterChain.doFilter(request, response);
    }


    private boolean isPublicEndpoint(String path, String method) {
        return (path.equals("/api/projects") && method.equals("POST")) ||
               (path.equals("/api/tasks") && method.equals("POST")) ||
               (path.equals("/api/auth/token") && method.equals("POST"));
    }
}
