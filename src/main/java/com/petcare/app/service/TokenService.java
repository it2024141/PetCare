package com.petcare.app.service;

import java.time.Instant;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

@Service
public class TokenService {
    private final AuthenticationManager manager;
    private final JwtEncoder encoder;

    public TokenService(AuthenticationManager manager, JwtEncoder encoder) {
        this.manager = manager;
        this.encoder = encoder;
    }

    public record Token(String accessToken, String tokenType, long expiresIn) {}

    public Token login(String email, String password) {
        var user = manager.authenticate(UsernamePasswordAuthenticationToken.unauthenticated(email, password));
        Instant now = Instant.now();
        var claims = JwtClaimsSet.builder().issuer("petcare").subject(user.getName())
                .issuedAt(now).expiresAt(now.plusSeconds(900))
                .claim("roles", user.getAuthorities().stream().map(GrantedAuthority::getAuthority).filter(role -> role.startsWith("ROLE_")).toList())
                .build();
        var header = JwsHeader.with(MacAlgorithm.HS256).build();
        var jwt = encoder.encode(JwtEncoderParameters.from(header, claims));
        return new Token(jwt.getTokenValue(), "Bearer", 900);
    }
}
