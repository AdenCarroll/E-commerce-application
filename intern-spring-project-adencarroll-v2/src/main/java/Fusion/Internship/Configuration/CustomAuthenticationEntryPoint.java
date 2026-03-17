package Fusion.Internship.Configuration;

import org.springframework.security.web.authentication.www.BasicAuthenticationEntryPoint;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

@Component
public class CustomAuthenticationEntryPoint extends BasicAuthenticationEntryPoint{

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException {

        String getAccept = request.getHeader("Accept");

        if(getAccept != null && getAccept.contains("application/json")){
            response.setContentType("application/json");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

             Map<String, Object> body = Map.of( 
                    "status", 401,
                    "error", "Unauthorized",
                    "message", "You must be logged in to access this resource",
                    "path", request.getRequestURI()
            );

            response.getWriter().write(objectMapper.writeValueAsString(body));
        }
        else{
            response.sendRedirect("/signIn");
        }
    }

    @Override
    public void afterPropertiesSet() {
        setRealmName("api");
        super.afterPropertiesSet();
    }
}