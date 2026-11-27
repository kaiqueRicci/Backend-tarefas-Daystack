package dev.kaiquericci.api_todolist_tarefas.configuration;

import dev.kaiquericci.api_todolist_tarefas.dto.DadosToken;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;

@Configuration
public class JwtTokenAuthorization {
    @Value("${jwt.secret}")
    private String secret;

    private SecretKey getSigninKey(){
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public boolean isValidToken(String token){

        try {
            getClaims(token);
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    private Claims getClaims(String token){
        return Jwts.parser()
                .verifyWith(getSigninKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public DadosToken getUsernameAndPerfil(String token){
        Claims claims = getClaims(token);
        String username = claims.getSubject();
        String perfil = claims.get("perfil", String.class);

        return new DadosToken(
                username,
                perfil
        );
    }
}
