package com.practo.service.serviceImpl;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.practo.entity.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.algorithm}")
    private String algorithmKey;

    @Value("${jwt.issuer}")
    private String issuer;

    @Value("${jwt.accessToken.expiry}")
    private int accessExpiryTime;

    @Value("${jwt.refreshToken.expiry}")
    private int refreshExpiryTime;

    private Algorithm algorithm;

    @PostConstruct
    public void postConstruct(){
        algorithm=Algorithm.HMAC256(algorithmKey);
    }

    private final String EMAIL="email";
    private final String MOBILE="mobile";
    public String generateAccessToken(User user){
        return JWT.create()
                .withClaim(EMAIL,user.getEmail())
                .withClaim(MOBILE,user.getMobile())
                .withExpiresAt(new Date(System.currentTimeMillis()+accessExpiryTime))
                .withIssuer(issuer)
                .sign(algorithm);
    }
    public String generateRefreshToken(User user){
        return JWT.create()
                .withClaim(EMAIL,user.getEmail())
                .withClaim(MOBILE,user.getMobile())
                .withExpiresAt(new Date(System.currentTimeMillis()+refreshExpiryTime))
                .withIssuer(issuer)
                .sign(algorithm);
    }

    public String getUsername(String token){
        DecodedJWT decodedJWT = JWT.require(algorithm).withIssuer(issuer).build().verify(token);
        String email = decodedJWT.getClaim(EMAIL).asString();
        String mobile = decodedJWT.getClaim(MOBILE).asString();
        if (email!=null && !email.isEmpty()){
            return email;
        }else if (mobile!=null && !mobile.isEmpty()){
            return mobile;
        }else {
            throw new IllegalArgumentException("Token does not contain a valid email or mobile ");
        }

    }


}
