package com.sujit.secuT.services;

import com.sujit.secuT.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTService {
    private  String skey="";
    public JWTService(){
        try {
            KeyGenerator ky= KeyGenerator.getInstance("hmacSHA256");
            SecretKey sk=ky.generateKey();
            skey=Base64.getEncoder().encodeToString(sk.getEncoded());
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

    }

    public String generateToken(User user) {
        Map<String ,Object> claMap=new HashMap<>();
        return Jwts.builder()
                .claims()
                .add(claMap)
                .subject(user.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+60*60*10))
                .and().signWith(key())
                .compact();
    }

    private Key key() {
        byte[] bb= Decoders.BASE64.decode(skey);
        return Keys.hmacShaKeyFor(bb);
    }


//    public String extractusername(String token) {
//
//    }
}
