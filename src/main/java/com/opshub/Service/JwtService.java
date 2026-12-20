//
//package com.opshub.Service;
//
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
//import org.springframework.security.oauth2.jwt.JwtClaimsSet;
//import org.springframework.security.oauth2.jwt.JwtEncoder;
//import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
//import org.springframework.security.oauth2.jwt.JwsHeader;
//import org.springframework.stereotype.Service;
//
//import java.time.Instant;
//import java.time.temporal.ChronoUnit;
//import java.util.List;
//
//@Service
//public class JwtService {
//
//    private final JwtEncoder jwtEncoder;
//
//    private static final long EXPIRATION_TIME = 3600;
//
//    public JwtService(JwtEncoder jwtEncoder) {
//        this.jwtEncoder = jwtEncoder;
//    }
//
//    public String generateToken(Authentication authentication) {
//
//        Instant now = Instant.now();
//
//        List<String> roles = authentication.getAuthorities()
//                .stream()
//                .map(GrantedAuthority::getAuthority)
//                .toList();
//
//        JwtClaimsSet claims = JwtClaimsSet.builder()
//                .issuer("opshub-api")
//                .issuedAt(now)
//                .expiresAt(now.plus(EXPIRATION_TIME, ChronoUnit.SECONDS))
//                .subject(authentication.getName())
//                .claim("roles", roles)
//                .build();
//
//        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
//
//        return jwtEncoder.encode(
//                JwtEncoderParameters.from(header, claims)
//        ).getTokenValue();
//    }
//}
