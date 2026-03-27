package com.pdv.api.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.pdv.api.model.Role;
import com.pdv.api.model.User;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TokenConfig {
    private String secret = "secret";

    public String generateToken(User user) {
        if (user == null) {
            throw new RuntimeException("Usuário não encontrado.");
        }

        // if (user.getCompany() == null) {
        // throw new RuntimeException("Usuário não possui empresa associada.");
        // }

        // if (user.getCompany().getId() == null) {
        // throw new RuntimeException("Empresa do usuário não possui ID.");
        // }
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.create()
                .withClaim("userId", user.getId())
                // .withClaim("company_id", user.getCompany().getId())
                .withSubject(user.getEmail())
                .withClaim("roles", user.getRoles().stream().map(Role::getName).toList())
                .withExpiresAt(Instant.now().plusSeconds(86400))
                .withIssuedAt(Instant.now())
                .sign(algorithm);
    };

    public DecodedJWT verifyToken(String token) {
        Algorithm alg = Algorithm.HMAC256(secret);
        return JWT.require(alg).build().verify(token);
    }

}
