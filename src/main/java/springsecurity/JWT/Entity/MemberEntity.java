package springsecurity.JWT.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "member")
@Getter
@Setter
public class MemberEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String firstname;
    private String lastname;
    private String gender;
    private String role;
    private String email;
    private String status;
    private String phone;
    private String active;

    public MemberEntity(String firstname, String lastname, String gender, String role, String email, String status,
                        String phone, String active) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.gender = gender;
        this.role = role;
        this.email = email;
        this.status = status;
        this.phone = phone;
        this.active = active;
    }

    public MemberEntity() {
    }
}
