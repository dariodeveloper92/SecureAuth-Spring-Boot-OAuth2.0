package payload;

import lombok.Data;

// DTO per ricevere i dati di registrazione
@Data
public class RegisterDto {
    private String username;
    private String email;
    private String password;
}
