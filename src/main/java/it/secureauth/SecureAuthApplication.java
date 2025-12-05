package it.secureauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
// AGGIUNGI QUESTE ANNOTAZIONI!
@ComponentScan(basePackages = {
        "it.secureauth",
        "config",
        "web.rest",
        "security",
        "service",
        "repository"  // Importante: includi il package repository
})
@EntityScan(basePackages = {
        "it.secureauth.entity",
        "entity"  // Se le tue entity sono nel package "entity"
})
@EnableJpaRepositories(basePackages = {
        "it.secureauth.repository",
        "repository"  // Se i repository sono nel package "repository"
})
public class SecureAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecureAuthApplication.class, args);
    }

    // RIMUOVI TEMPORANEAMENTE il CommandLineRunner finché non risolvi
    // @Bean
    // public CommandLineRunner initRoles(RoleRepository roleRepository) {
    //     return args -> {
    //         // Crea ruoli di default
    //         createRoleIfNotExists("ROLE_USER", roleRepository);
    //         createRoleIfNotExists("ROLE_ADMIN", roleRepository);
    //     };
    // }

    // private void createRoleIfNotExists(String roleName, RoleRepository roleRepository) {
    //     if (roleRepository.findByName(roleName).isEmpty()) {
    //         Role role = new Role();
    //         role.setName(roleName);
    //         roleRepository.save(role);
    //         System.out.println("Creato ruolo: " + roleName);
    //     }
    // }
}