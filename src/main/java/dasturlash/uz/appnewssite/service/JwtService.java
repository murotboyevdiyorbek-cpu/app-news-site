package dasturlash.uz.appnewssite.service;

import dasturlash.uz.appnewssite.dto.JwtDTO;
import dasturlash.uz.appnewssite.entity.RoleEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Set;

@Service
public class JwtService {

    private final int tokenLiveTime = 1000 * 3600 * 24;

    private final String secretKey =
            "veryLongSecretaayevlasharaaxmojonjnijonsurbygahularnioqigaolsangizgaoqan";

    public  String generateToken(String username, Set<RoleEntity> lavozims) {

        Date date = new Date();

        return Jwts
                .builder()
                .subject(username)
                .issuedAt(date)
                .expiration(new Date(date.getTime() + tokenLiveTime))
                .signWith(getSignInKey())
                .compact();
    }

    public JwtDTO decode(String token) {

        Claims claims = Jwts
                .parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        String username = claims.getSubject();

        return new JwtDTO(username);
    }

    public String loadUsernameByToken(String token){
        return Jwts
                .parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    private SecretKey getSignInKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }
}
