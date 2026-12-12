package springsecurity.JWT.Entity;

import lombok.Getter;
import lombok.Setter;


@Setter
@Getter

public class RegisterRequest {
    private String username;
    private String password;
    private String status;
    private String message;
    private String phone;
    private String role;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private String Active;
    private long userId;

    public RegisterRequest() {
    }

    public RegisterRequest(String username, String password, String status, String message, String phone, String role, String firstName, String lastName, String email, String gender, String active,
                           long userId) {
        this.username = username;
        this.password = password;
        this.status = status;
        this.message = message;
        this.phone = phone;
        this.role = role;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.gender = gender;
        Active = active;
        this.userId = userId;
    }
}
