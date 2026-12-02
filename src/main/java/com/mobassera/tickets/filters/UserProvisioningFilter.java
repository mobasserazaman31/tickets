package com.mobassera.tickets.filters;

import java.io.IOException;
import java.time.LocalDateTime;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.mobassera.tickets.domain.entities.User;
import com.mobassera.tickets.repositories.UserRepository;

import java.util.UUID;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor 
@Slf4j 
public class UserProvisioningFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if (authentication != null && authentication.isAuthenticated() && authentication.getPrincipal() instanceof Jwt jwt) {
                // Provision the user
                UUID keycloakId = UUID.fromString(jwt.getSubject());
                if (!userRepository.existsById(keycloakId)) {
                    User user = new User();
                    user.setId(keycloakId);
                    user.setUsername(jwt.getClaimAsString("preferred_username"));
                    user.setEmail(jwt.getClaimAsString("email"));
                    userRepository.save(user);
                    log.info("Provisioned new user with ID {}", keycloakId);
                }else{
                    log.info("User with ID {} already exists", keycloakId);
                }

            }

            filterChain.doFilter(request, response);
    }
}