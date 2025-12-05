package web.rest;

import entity.Role;
import entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final AuthenticationManager authenticationManager;
    private final security.JwtTokenProvider tokenProvider;
    private final repository.UserRepository userRepository;
    private final repository.RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager, security.JwtTokenProvider tokenProvider, repository.UserRepository userRepository,
                          repository.RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody payload.RegisterDto registerDto) {

        logger.info("=== INIZIO REGISTRAZIONE ===");

        try {
            // Verifica se l'Username o l'Email esistono già nel DB
            if(userRepository.findByUsername(registerDto.getUsername()).isPresent()){
                return new ResponseEntity<>("Username already taken!", HttpStatus.BAD_REQUEST);
            }
            if(userRepository.existsByEmail(registerDto.getEmail())){
                return new ResponseEntity<>("Email already in use!", HttpStatus.BAD_REQUEST);
            }

            // Crea il nuovo oggetto User
            User user = new User();
            user.setUsername(registerDto.getUsername());
            user.setEmail(registerDto.getEmail());
            user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

            // Assegna il ruolo predefinito ("ROLE_USER")
            Optional<Role> userRoleOpt = roleRepository.findByName("ROLE_USER");

            if (userRoleOpt.isEmpty()) {
                logger.info("Ruolo ROLE_USER non trovato, creazione...");
                // CORREZIONE QUI: usa il costruttore corretto
                Role userRole = new Role("ROLE_USER"); // Solo il nome
                roleRepository.save(userRole);
                user.setRoles(Collections.singleton(userRole));
                logger.info("Ruolo ROLE_USER creato");
            } else {
                logger.info("Ruolo ROLE_USER trovato: {}", userRoleOpt.get().getName());
                user.setRoles(Collections.singleton(userRoleOpt.get()));
            }

            // Salva l'utente nel database
            User savedUser = userRepository.save(user);
            logger.info("Utente salvato con successo! ID: {}, Username: {}",
                    savedUser.getId(), savedUser.getUsername());

            logger.info("=== REGISTRAZIONE COMPLETATA CON SUCCESSO ===");
            return new ResponseEntity<>("User registered successfully! Please login.", HttpStatus.CREATED);

        } catch (Exception e) {
            logger.error("=== ERRORE DURANTE LA REGISTRAZIONE ===", e);
            return new ResponseEntity<>("Registration failed: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // AGGIUNGI QUESTO METODO PER IL LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody payload.LoginDto loginDto) {
        logger.info("=== TENTATIVO LOGIN ===");
        logger.info("Username: {}", loginDto.getUsername());

        try {
            // 1. Autentica l'utente
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginDto.getUsername(),
                            loginDto.getPassword()
                    )
            );

            // 2. Imposta l'autenticazione nel SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 3. Genera il token JWT
            String token = tokenProvider.generateToken(authentication);
            logger.info("Token JWT generato per l'utente: {}", loginDto.getUsername());

            // 4. Crea la risposta
            payload.JwtAuthResponse response = new payload.JwtAuthResponse(token);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Errore durante il login: ", e);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Login failed: Invalid username or password");
        }
    }
}