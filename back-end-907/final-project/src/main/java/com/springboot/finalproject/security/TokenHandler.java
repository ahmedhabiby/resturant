package com.springboot.finalproject.security;

import com.springboot.finalproject.Dto.UserDto;
import com.springboot.finalproject.Service.UserService;
import com.springboot.finalproject.model.Role1;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.Objects;

@Component
public class TokenHandler {
    private JwtToken jwtToken;
    private final UserService userService;
    private final JwtBuilder jwtBuilder;
    private final JwtParser jwtParser;
    private final Duration duration;
    @Autowired
    public TokenHandler(JwtToken jwtToken, UserService userService) {
        duration = jwtToken.getDuration();
       Key key= Keys.hmacShaKeyFor(jwtToken.getSecret().getBytes());
       jwtBuilder= Jwts.builder().signWith(key);
       jwtParser= Jwts.parserBuilder().setSigningKey(key).build();
        this.jwtToken = jwtToken;
        this.userService = userService;
    }
    public String createToken(UserDto userDto){
        return jwtBuilder.setSubject(userDto.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(Date.from(Instant.now().plus(duration)))
                .claim("roles",userDto.getRole1s().stream().map(Role1::getCode).toList())
                .compact();
    }
    public UserDto validateToken(String token){
            if(!jwtParser.isSigned(token)) return null;
        Claims claims= jwtParser.parseClaimsJws(token).getBody();
        String username= claims.getSubject();
        Date expiration= claims.getExpiration();
        Date issuedAt= claims.getIssuedAt();
        UserDto userDto= userService.getUserByName(username);
        boolean isValid= Objects.nonNull(userDto) && expiration.after(new Date()) && issuedAt.before(expiration);
        if (isValid) return userDto;
        return null;
    }
}
