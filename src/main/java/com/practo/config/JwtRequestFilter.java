package com.practo.config;

import com.practo.entity.User;
import com.practo.repository.UserRepository;
import com.practo.service.serviceImpl.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Optional;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {

    private JwtService jwtService;
    private UserRepository userRepository;

    public JwtRequestFilter(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String tokenHeader = request.getHeader("Authorization");
        if (tokenHeader!=null && tokenHeader.startsWith("Bearer ")){
            try {
                String token = tokenHeader.substring(8, tokenHeader.length() - 1);
                String username = jwtService.getUsername(token);
                User user=null;
                if (username!=null){
                    Optional<User> byEmail = userRepository.findByEmail(username);
                    Optional<User> byMobile = userRepository.findByMobile(username);
                    if (byEmail.isPresent()){
                        user=byEmail.get();
                    }else if (byMobile.isPresent()){
                        user=byMobile.get();
                    }
                }
                UsernamePasswordAuthenticationToken authenticationToken=
                        new UsernamePasswordAuthenticationToken(user,null, Collections.singletonList(new SimpleGrantedAuthority(user.getRole())));
                authenticationToken.setDetails(new WebAuthenticationDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }catch (Exception e) {
                throw new BadCredentialsException("Invalid Token received", e);
            }
        }
        filterChain.doFilter(request,response);
    }
}
