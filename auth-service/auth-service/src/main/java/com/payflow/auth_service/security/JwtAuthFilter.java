package com.payflow.auth_service.security;

import java.io.IOException;
import java.util.Collections;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.payflow.auth_service.common.ApiMessage;
import com.payflow.auth_service.repository.UserSessionRepository;
import com.payflow.auth_service.util.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
	
	 private final JwtUtil jwtUtil;
     private UserSessionRepository userSessionRepository;

	    public JwtAuthFilter(JwtUtil jwtUtil, UserSessionRepository userSessionRepository) {
	        this.jwtUtil = jwtUtil;
	        this.userSessionRepository = userSessionRepository;
	    }

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		 String header = request.getHeader("Authorization");
	        if (header != null && header.startsWith("Bearer ")) {
	            String token = header.substring(7);
	         //  CHECK SESSION OF EVERY REQUEST
	            if (!userSessionRepository.findByTokenAndActiveTrue(token).isPresent()) {
	                 throw new RuntimeException(ApiMessage.SESSSION_LOGGED.getMessage());
	            }
	            try {
	                String email = jwtUtil.extractEmail(token);
	                // Create authentication object
	                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(email,null,Collections.emptyList());
	                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                SecurityContextHolder.getContext().setAuthentication(auth);
	            } catch (Exception e) {
	                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	                return;
	            }
	        }

	        filterChain.doFilter(request, response);
	    }
		
	}


