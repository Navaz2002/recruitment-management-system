package com.navaz.rms.filters;

import com.navaz.rms.configurations.CustomAuthEntryPoint;
import com.navaz.rms.entities.Role;
import com.navaz.rms.services.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@AllArgsConstructor
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomAuthEntryPoint customAuthEntryPoint;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || authHeader.isBlank() || !(authHeader.startsWith("Bearer")) ) {

            filterChain.doFilter(request, response);
            return;

        }

        String token = authHeader.replace("Bearer ", "");


        if (! jwtService.isValid(token)) {
            System.out.println("Invalid token");
            customAuthEntryPoint.commence(request, response, new BadCredentialsException("Invalid token or expired"));
            return;

        }

        Long userId = jwtService.getUserId(token);
        Role role = jwtService.getRole(token);


        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                userId,
                null,
                List.of(new SimpleGrantedAuthority("ROLE_" +role))
        );
        authentication.setDetails( new WebAuthenticationDetailsSource().buildDetails(request));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request, response);

    }
}
