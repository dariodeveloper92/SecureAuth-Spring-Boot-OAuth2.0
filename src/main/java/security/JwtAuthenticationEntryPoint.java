package security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationEntryPoint.class);

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {

        logger.warn("=== ACCESSO NON AUTORIZZATO (401) ===");
        logger.warn("Path richiesto: {}", request.getRequestURI());
        logger.warn("Metodo HTTP: {}", request.getMethod());
        logger.warn("AuthException: {}", authException.getMessage());
        logger.warn("Remote address: {}", request.getRemoteAddr());

        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.getWriter().write(
                "{\"error\": \"Access Denied: You must be authenticated to access this resource.\"}"
        );

        logger.warn("Risposta 401 inviata al client");
    }
}