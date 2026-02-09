package com.Product.Product;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    //@Value("${jwt.secret}")
    private  String SECRET="this-is-my-secret-key-for-java-project";

    public  Claims getTokenData(String userToken) {
        System.out.println("JWT SECRET = " + SECRET);

        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
                .build()
                .parseSignedClaims(userToken)
                .getPayload();

    }

    public  boolean cheakToken(String token){
        try{
            getTokenData(token);
            return true;
        }
        catch (Exception exc){
            return false;
        }
    }
}
