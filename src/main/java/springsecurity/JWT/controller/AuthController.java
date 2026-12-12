package springsecurity.JWT.controller;

import springsecurity.JWT.Entity.JwtResponse;
import springsecurity.JWT.Entity.LoginRequest;
import springsecurity.JWT.Entity.RegisterRequest;
import springsecurity.JWT.Service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request){

        return authService.register(request);

    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request){

        return authService.login(request);

    }
}
