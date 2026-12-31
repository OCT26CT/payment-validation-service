package com.hulkhiretech.payment.security;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Collections;

import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.hulkhiretech.payment.service.interfaces.HmacSha256Service;
import com.hulkhiretech.payment.util.JsonUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class HmacFilter extends OncePerRequestFilter {

    private final HmacSha256Service hmacSha256Service;
    private final JsonUtil jsonUtil;

    public HmacFilter(HmacSha256Service hmacSha256Service, JsonUtil jsonUtil) {
        this.hmacSha256Service = hmacSha256Service;
        this.jsonUtil = jsonUtil;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        WrappedRequest wrappedRequest = new WrappedRequest(request);

        log.info("HMAC Filter: Processing request to {}", wrappedRequest.getRequestURI());

        String incomingHmacSignature = wrappedRequest.getHeader("HMAC-Signature");

        log.info("HMAC Filter: Incoming HMAC-Signature: {}", incomingHmacSignature);

        StringBuilder requestBody = new StringBuilder();
        BufferedReader reader = wrappedRequest.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            requestBody.append(line);
        }
        reader.close();

        log.info("Requested body received: {}", requestBody.toString());
        String reqAsJson = jsonUtil.prepareFormattedJson(requestBody.toString());

        log.info("HMAC Filter: Request body as JSON preformatted reqAsJson: {}", reqAsJson);

        log.info("hmacSha256Service: {}", hmacSha256Service);

        hmacSha256Service.verifySignature(reqAsJson, incomingHmacSignature);

        log.info("HMAC Filter: HMAC signature validation passed for request: {}", wrappedRequest.getRequestURI());

        setAuthenticationInSecurityContext(wrappedRequest, incomingHmacSignature);

        filterChain.doFilter(wrappedRequest, response);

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
