package web.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    // Questo endpoint richiede un token valido per essere raggiunto
    @GetMapping("/protected")
    public ResponseEntity<String> getProtectedData() {
        return ResponseEntity.ok("Accesso riuscito! Questo endpoint è protetto dal JWT.");
    }

    // Potresti anche testare un endpoint con restrizioni di ruolo se ne aggiungi uno
    /*
    @GetMapping("/admin-only")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> getAdminData() {
        return ResponseEntity.ok("Accesso Admin riuscito!");
    }
    */
}