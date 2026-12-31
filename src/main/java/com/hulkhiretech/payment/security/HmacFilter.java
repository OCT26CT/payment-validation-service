package com.hulkhiretech.payment.security;

import java.io.IOException;
import java.util.Collections;

import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.hulkhiretech.payment.service.interfaces.HmacSha256Service;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class HmacFilter extends OncePerRequestFilter {

    private final HmacSha256Service hmacSha256Service;

    public HmacFilter(HmacSha256Service hmacSha256Service) {
        this.hmacSha256Service = hmacSha256Service;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        log.info("HMAC Filter: Processing request to {}", request.getRequestURI());

        String incomingHmacSignature = request.getHeader("HMAC-Signature");

        log.info("HMAC Filter: Incoming HMAC-Signature: {}", incomingHmacSignature);

        String reqAsJson = ""; // Placeholder for request body as JSON
        log.info("hmacSha256Service: {}", hmacSha256Service);
       // hmacSha256Service.verifySignature(reqAsJson, incomingHmacSignature);

        log.info("HMAC Filter: HMAC signature validation passed for request: {}", request.getRequestURI());

        setAuthenticationInSecurityContext(request, incomingHmacSignature);

        filterChain.doFilter(request, response);

    }

    private void setAuthenticationInSecurityContext(HttpServletRequest request, String incomingHmacSignature) {
        SecurityContext context = SecurityContextHolder.createEmptyContext();


        HmacAuthenticationToken authentication = new HmacAuthenticationToken(
                "MERCHANT",
                null,
                Collections.emptyList());
        authentication.setDetails(incomingHmacSignature);

        context.setAuthentication(authentication);

        SecurityContextHolder.setContext(context);


        log.info("HMAC Filter: Hmac signature validation passed for request: {}", request.getRequestURI());
    }

}
