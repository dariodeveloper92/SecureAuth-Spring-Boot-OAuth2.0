package payload;

import lombok.Data;

// DTO per ricevere le credenziali di accesso
@Data
public class LoginDto {
    private String username;
    private String password;
}