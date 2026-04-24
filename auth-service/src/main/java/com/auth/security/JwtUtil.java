
package com.auth.security;

import io.jsonwebtoken.*;
import java.util.Date;

public class JwtUtil {
 private String secret="secret";

 public String generateToken(String username){
  return Jwts.builder()
   .setSubject(username)
   .setIssuedAt(new Date())
   .setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
   .signWith(SignatureAlgorithm.HS256,secret)
   .compact();
 }
}
