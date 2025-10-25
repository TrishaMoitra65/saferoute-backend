package com.SafeRoute.safepath.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.security.web.webauthn.authentication.WebAuthnAuthentication;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    private SecretKey jwtSecretKey;
    private UserDetailsService userDetailsService;

    @Autowired
    public JwtAuthFilter(SecretKey jwtsecretKey, UserDetailsService userDetailsService){
        this.jwtSecretKey=jwtsecretKey;
        this.userDetailsService =userDetailsService;
        }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
      String authHeader = request.getHeader("Authorization");

      if(authHeader == null || !authHeader.startsWith("Bearer")){
          filterChain.doFilter(request , response);
          return;
    }

      String jwt =authHeader.substring(7);
      String userEmail;

      try{
          Claims claims = Jwts.parserBuilder().setSigningKey(jwtSecretKey).build().parseClaimsJws(jwt).getBody();
          userEmail = claims.getSubject();
      } catch (Exception e) {
          response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired token");
          return;

      }

      if(userEmail !=null && SecurityContextHolder.getContext().getAuthentication()==null){
          UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

          UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                  userDetails,null,userDetails.getAuthorities()
          );

          authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
          SecurityContextHolder.getContext().setAuthentication(authToken);
      }
      filterChain.doFilter(request, response);

    }


}
