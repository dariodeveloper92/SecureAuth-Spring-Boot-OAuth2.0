package service;


import entity.User;
import service.dto.RegisterRequest;

public interface AuthService {
    service.dto.JwtResponse authenticateUser(service.dto.LoginRequest request);
    User registerUser(RegisterRequest request);
}
