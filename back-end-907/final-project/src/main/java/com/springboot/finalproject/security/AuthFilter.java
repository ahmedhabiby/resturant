package com.springboot.finalproject.security;

import com.springboot.finalproject.Dto.UserDto;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@Component
public class AuthFilter extends OncePerRequestFilter {
    private final TokenHandler tokenHandler;
    @Autowired
    public AuthFilter(TokenHandler tokenHandler) {
        this.tokenHandler = tokenHandler;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = request.getHeader("Authorization");
        if(Objects.isNull(token) || !token.startsWith("Bearer ")){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        token=token.substring(7);
        UserDto userDto= tokenHandler.validateToken(token);
        if(Objects.isNull(userDto)){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }
        List<SimpleGrantedAuthority> authorities=userDto.getRole1s().stream().map(role->new SimpleGrantedAuthority("ROLE_"+role.getCode())).toList();
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken=new UsernamePasswordAuthenticationToken(
                userDto.getUsername(),userDto.getPassword(),authorities
        );
        SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
        filterChain.doFilter(request,response);

    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return request.getRequestURI().contains("login")||request.getRequestURI().contains("signup")||request.getRequestURI().contains("v3")||request.getRequestURI().contains("swagger-ui");
    }
}
