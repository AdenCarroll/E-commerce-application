package Fusion.Internship.Configuration;

import Fusion.Internship.Service.UserDetailsServiceImpl;
import Fusion.Internship.Utils.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
 
import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


        //Checks all cookies looking for "jwt"
        //if found saves its value and logs
        Cookie[] cookies = request.getCookies();
        String token = null;

        System.out.println("Cookies found:");
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                System.out.println(" - " + cookie.getName() + " : " + cookie.getValue());
                if ("jwt".equals(cookie.getName())) {
                    token = cookie.getValue();
                }
            }
        } else {
            System.out.println("No cookies found");
        }

        if (token == null || token.isEmpty()) {
            System.out.println("No JWT token found in cookies");
            filterChain.doFilter(request, response);
            return;
        }

        System.out.println("JWT token: " + token);

        //Extracts username(email) from the token also ensures valid token signature
        String email = null;
        try {
            email = jwtUtil.extractUsername(token);
            System.out.println("Extracted username from token: " + email);
        } catch (Exception e) {
            System.out.println("Failed to extract username from token: " + e.getMessage());
            filterChain.doFilter(request, response);
            return;
        }

        //If email is found and no authenication already exists it creates a UserDetails for that email
        //validate the token against that user and creates a UsernamePasswordAuthenticationToken(spring security object for authenticated users)
        //then sets SecurityContextHolder(tells spring that this request is authenticated)
        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(email);

            boolean isValid = jwtUtil.validateToken(token, userDetails);
            System.out.println("Token validation result: " + isValid);

            if (isValid ) { //isValid calls jwtUtil.validateToken
                UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                SecurityContextHolder.getContext().setAuthentication(authToken);
                System.out.println("SecurityContextHolder set with authentication");
            } else {
                System.out.println("Token is invalid");
            }
        }

        filterChain.doFilter(request, response);
    }
}