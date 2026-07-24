package com.sartex.qualityai.security;

import org.springframework.stereotype.Component;
import java.util.Date;

@Component
public class JwtUtils {
    // Secret key simple pour le développement
    private final String jwtSecret = "SartexSecretKeyForQualityAIApplication2026";
    private final int jwtExpirationMs = 86400000; // 1 jour

    public String generateTokenFromUsername(String username) {
        // En attendant de rajouter la dépendance io.jsonwebtoken si besoin,
        // on fait une simulation propre ou on utilise un format basique pour compiler
        return java.util.Base64.getEncoder().encodeToString((username + ":" + (new Date().getTime() + jwtExpirationMs)).getBytes());
    }

    public String getUserNameFromJwtToken(String token) {
        String decoded = new String(java.util.Base64.getDecoder().decode(token));
        return decoded.split(":")[0];
    }

    public boolean validateJwtToken(String authToken) {
        try {
            String decoded = new String(java.util.Base64.getDecoder().decode(authToken));
            long expiry = Long.parseLong(decoded.split(":")[1]);
            return expiry > new Date().getTime();
        } catch (Exception e) {
            return false;
        }
    }
}