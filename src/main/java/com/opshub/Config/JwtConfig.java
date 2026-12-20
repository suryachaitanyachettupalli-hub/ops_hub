//
//package com.opshub.Config;
//
//import com.nimbusds.jose.jwk.JWK;
//import com.nimbusds.jose.jwk.JWKSet;
//import com.nimbusds.jose.jwk.OctetSequenceKey;
//import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
//import com.nimbusds.jose.jwk.source.JWKSource;
//import com.nimbusds.jose.proc.SecurityContext;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
//import org.springframework.security.oauth2.jwt.JwtDecoder;
//import org.springframework.security.oauth2.jwt.JwtEncoder;
//import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
//import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
//
//import javax.crypto.SecretKey;
//import javax.crypto.spec.SecretKeySpec;
//import java.util.Base64;
//
//@Configuration
//public class JwtConfig {
//
//    @Value("${opshub.jwt.secret}")
//    private String jwtSecret;
//
//    @Bean
//    public SecretKey secretKey() {
//
//        byte[] decodedKey = Base64.getDecoder().decode(jwtSecret);
//
//        if (decodedKey.length < 32) {
//            throw new IllegalArgumentException(
//                    "JWT secret must contain at least 256 bits"
//            );
//        }
//
//        return new SecretKeySpec(decodedKey, "HmacSHA256");
//    }
//
//    @Bean
//    public JwtEncoder jwtEncoder(SecretKey secretKey) {
//
//        JWK jwk = new OctetSequenceKey.Builder(secretKey)
//                .keyID("opshub-key")
//                .algorithm(com.nimbusds.jose.JWSAlgorithm.HS256)
//                .build();
//
//        JWKSource<SecurityContext> jwkSource =
//                new ImmutableJWKSet<>(new JWKSet(jwk));
//
//        return new NimbusJwtEncoder(jwkSource);
//    }
//
//    @Bean
//    public JwtDecoder jwtDecoder(SecretKey secretKey) {
//
//        return NimbusJwtDecoder
//                .withSecretKey(secretKey)
//                .macAlgorithm(MacAlgorithm.HS256)
//                .build();
//    }
//}
