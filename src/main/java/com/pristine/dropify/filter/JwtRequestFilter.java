package com.pristine.dropify.filter;

import com.pristine.dropify.entity.User;
import com.pristine.dropify.repository.UserRepository;
import com.pristine.dropify.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");

        String flatNo = null;
        String jwt = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            jwt = authHeader.substring(7);
            flatNo = jwtUtil.extractUsername(jwt);
            System.err.println(flatNo);
        }

        if (flatNo != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            User user = userRepository.findByFlatNo(flatNo);
            if (user != null && jwtUtil.extractUsername(jwt).equals(user.getFlatNo())) {
                UsernamePasswordAuthenticationToken token =
                        new UsernamePasswordAuthenticationToken(flatNo, null, new ArrayList<>());
                SecurityContextHolder.getContext().setAuthentication(token);
            }
        }

        filterChain.doFilter(request, response);
    }
}
