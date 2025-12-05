package config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import security.JwtAuthenticationEntryPoint;
import security.JwtAuthenticationFilter;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private static final Logger logger = LoggerFactory.getLogger(SecurityConfig.class);

    private final JwtAuthenticationFilter jwtFilter;
    private final JwtAuthenticationEntryPoint authenticationEntryPoint;

    public SecurityConfig(JwtAuthenticationFilter jwtFilter,
                          JwtAuthenticationEntryPoint authenticationEntryPoint) {
        logger.info("SecurityConfig inizializzato");
        this.jwtFilter = jwtFilter;
        this.authenticationEntryPoint = authenticationEntryPoint;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        logger.info("Creazione PasswordEncoder BCrypt");
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        logger.info("Configurazione SecurityFilterChain in corso...");

        http
                // 1. DISABILITA CSRF IN MODO ESPLICITO
                .csrf(csrf -> {
                    logger.info("Disabilitazione CSRF");
                    csrf.disable();
                })

                // 2. CONFIGURA CORS
                .cors(cors -> {
                    logger.info("Configurazione CORS");
                    cors.configurationSource(corsConfigurationSource());
                })

                // 3. DISABILITA COMPLETAMENTE LE SESSIONI
                .sessionManagement(session -> {
                    logger.info("Configurazione sessione stateless");
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
                })

                // 4. CONFIGURA LE AUTORIZZAZIONI
                .authorizeHttpRequests(authorize -> {
                    logger.info("Configurazione autorizzazioni:");
                    logger.info("  - /api/auth/** -> PERMIT_ALL");
                    logger.info("  - /error -> PERMIT_ALL");
                    logger.info("  - Tutte le altre richieste -> AUTHENTICATED");
                    authorize
                            .requestMatchers("/api/auth/**").permitAll()
                            .requestMatchers("/error").permitAll()  // Importante per gestire errori
                            .anyRequest().authenticated();
                })

                // 5. CONFIGURA EXCEPTION HANDLING
                .exceptionHandling(exceptions -> {
                    logger.info("Configurazione AuthenticationEntryPoint");
                    exceptions.authenticationEntryPoint(authenticationEntryPoint);
                })

                // 6. DISABILITA FORM LOGIN, HTTP BASIC E LOGOUT
                .formLogin(form -> {
                    logger.info("Disabilitazione form login");
                    form.disable();
                })
                .httpBasic(httpBasic -> {
                    logger.info("Disabilitazione HTTP Basic");
                    httpBasic.disable();
                })
                .logout(logout -> {
                    logger.info("Disabilitazione logout");
                    logout.disable();
                })

                // 7. AGGIUNGI FILTRO JWT
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        logger.info("SecurityFilterChain configurata con successo");
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        logger.info("Configurazione CORS");
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:3000", "http://localhost:8080"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "X-Requested-With"));
        configuration.setExposedHeaders(List.of("Authorization"));
        configuration.setAllowCredentials(true);
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        logger.info("Creazione AuthenticationManager");
        return authConfig.getAuthenticationManager();
    }
}