package com.wipro.security;
 
import java.io.IOException;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
 
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
 
@Component
public class JwtFilter extends OncePerRequestFilter {
 
    @Autowired
    private JwtUtil jwtUtil;
 
    @Autowired
    private CustomUserDetailsService userService;
 
 
    @Override
    protected void doFilterInternal(
 
            HttpServletRequest request,
 
            HttpServletResponse response,
 
            FilterChain chain)
 
            throws ServletException, IOException {
 
        /*
         * STEP 1
         * Skip JWT validation for public endpoints
         */
 
        String path = request.getServletPath();
 
        if (path.equals("/api/users/register")
                || path.startsWith("/auth")
                || path.startsWith("/swagger-ui")
                || path.startsWith("/v3/api-docs")
                || path.startsWith("/ws-chat")) {
 
            chain.doFilter(request, response);
 
            return;
        }
 
 
        /*
         * STEP 2
         * Read Authorization header
         */
 
        String authHeader =
                request.getHeader("Authorization");
 
        String token = null;
 
        String username = null;
 
 
        /*
         * STEP 3
         * Extract token
         */
 
        if (authHeader != null
                && authHeader.startsWith("Bearer ")) {
 
            token = authHeader.substring(7);
 
            try {
 
                username =
                        jwtUtil.extractUsername(token);
 
            } catch (Exception e) {
 
                System.out.println(
                        "Invalid JWT Token");
            }
        }
 
 
        /*
         * STEP 4
         * Validate token and authenticate
         */
 
        if (username != null
                && SecurityContextHolder
                .getContext()
                .getAuthentication() == null) {
 
            UserDetails userDetails =
                    userService.loadUserByUsername(
                            username);
 
 
            if (jwtUtil.validateToken(
                    token,
                    username)) {
 
                UsernamePasswordAuthenticationToken
                        authToken =
 
                        new
                        UsernamePasswordAuthenticationToken(
 
                                userDetails,
 
                                null,
 
                                userDetails
                                        .getAuthorities()
                        );
 
                authToken.setDetails(
 
                        new
                        WebAuthenticationDetailsSource()
 
                                .buildDetails(request)
                );
 
 
                SecurityContextHolder
 
                        .getContext()
 
                        .setAuthentication(authToken);
            }
        }
 
 
        /*
         * STEP 5
         * Continue filter chain
         */
 
        chain.doFilter(request, response);
    }
}
 