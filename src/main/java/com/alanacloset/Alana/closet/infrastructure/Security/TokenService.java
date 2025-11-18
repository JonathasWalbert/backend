package com.alanacloset.Alana.closet.infrastructure.Security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.alanacloset.Alana.closet.infrastructure.entitys.Users.Users;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
public class TokenService {
    private static final String ISSUER = "Rose Burguer";

    @Value("${api.security.token.secret}")
    private String secret;

    public String generateToken(Users user) {
        try {
            var algoritmo = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer(ISSUER)
                    .withSubject(user.getEmail())
                    .withClaim("roles", List.of(user.getRole().name()))
                    .withExpiresAt(expirationDate())
                    .sign(algoritmo);
        } catch (JWTCreationException exception){
            throw new RuntimeException("Erro ao gerar token " + exception.getMessage());
        }
    }

    private Instant expirationDate() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }

    public DecodedJWT getDecodedJWT(String tokenJWT) {
        try {
            var algoritmo = Algorithm.HMAC256(secret);
            return JWT.require(algoritmo)
                    .withIssuer(ISSUER)
                    .build()
                    .verify(tokenJWT);

        } catch (JWTVerificationException exception){
            throw new RuntimeException("Token inválido ou expirado: " + exception.getMessage());
        }
    }

    public String getSubject(String tokenJWT) {
        try {
            return getDecodedJWT(tokenJWT).getSubject();
        } catch (JWTVerificationException exception){
           throw new RuntimeException("Token inválido ou expirado: " + exception.getMessage());
        }
    }

    public List<String> getRoles(String tokenJWT) {
        try {
            return getDecodedJWT(tokenJWT).getClaim("roles").asList(String.class);
        } catch (JWTVerificationException exception){
            throw new RuntimeException("Token inválido ou expirado: " + exception.getMessage());
        }
    }
}
