package com.geniescale.dglobehaul;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.security.Key;

@EnableJpaAuditing(auditorAwareRef = "auditorAware")
@SpringBootApplication
public class DglobehaulApplication {

    public static void main(String[] args) {
        SpringApplication.run(DglobehaulApplication.class, args);
        Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String base64Key = java.util.Base64.getEncoder().encodeToString(key.getEncoded());
        System.out.println("Clé Base64 sécurisée : " + base64Key);
    }

}
