package service;

import entity.User;
import service.dto.RegisterRequest;

public interface UserService {

    User registerUser(RegisterRequest req);
}
