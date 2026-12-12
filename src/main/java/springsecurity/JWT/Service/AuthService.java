package springsecurity.JWT.Service;

import springsecurity.JWT.Entity.JwtResponse;
import springsecurity.JWT.Entity.LoginRequest;
import springsecurity.JWT.Entity.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest request);

    JwtResponse login(LoginRequest request);
}
