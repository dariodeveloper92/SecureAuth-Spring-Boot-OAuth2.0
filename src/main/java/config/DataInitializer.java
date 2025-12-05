package config;

import entity.Role;
import repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initRoles(RoleRepository roleRepository) {
        return args -> {
            // Crea i ruoli di default se non esistono
            String[] defaultRoles = {"ROLE_USER", "ROLE_ADMIN"};

            for (String roleName : defaultRoles) {
                if (!roleRepository.findByName(roleName).isPresent()) {
                    Role role = new Role(roleName);
                    roleRepository.save(role);
                    System.out.println("Ruolo creato: " + roleName);
                }
            }
        };
    }
}