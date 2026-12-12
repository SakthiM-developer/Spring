package springsecurity.JWT.Service;

import springsecurity.JWT.Entity.LoginResponse;
import springsecurity.JWT.Entity.MemberEntity;
import springsecurity.JWT.Entity.RegisterRequest;
import springsecurity.JWT.Entity.UserEntity;
import springsecurity.JWT.Repository.MemberRepository;
import springsecurity.JWT.Repository.UserRepository;
import springsecurity.JWT.Security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CreateLoginService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private MemberRepository memberRepo;

    public RegisterRequest createLogin(RegisterRequest request){

        UserEntity req = new UserEntity();
        RegisterRequest ret = new RegisterRequest();
        try{
            String username = request.getUsername();
            String password = request.getPassword();
            String role = request.getRole();
            req.setUsername(username);
            req.setPassword(password);
            req.setRole(role);
            userRepo.save(req);
            ret.setStatus("Success");
            ret.setMessage("User Added Successfully");
        }catch (Exception e){
            e.printStackTrace();
            ret.setStatus("Failure");
            ret.setMessage(e.getMessage());
        }

        return ret;
    }
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public RegisterRequest login(RegisterRequest request){

        RegisterRequest ret = new RegisterRequest();
        try {
            String username = request.getUsername();
            String password = request.getPassword();
            Optional<UserEntity> entity = userRepo.findByUsername(username);
            UserEntity user = entity.get();
            String token = jwtService.generateToken(user.getUsername());

            LoginResponse.LoginData data =
                    new LoginResponse.LoginData();

            data.setUserId(user.getId());
            data.setUsername(user.getUsername());
            data.setAccessToken(token);
            data.setTokenType("Bearer");
            if (!entity.isPresent()) {
                ret.setStatus("Failure");
                ret.setMessage("Invalid username or password");
                return ret;
            }

            if (passwordEncoder.matches(password, entity.get().getPassword())) {
                ret.setStatus("Success");
                ret.setMessage("Login Successful");
                ret.setUsername(username);
                ret.setRole(entity.get().getRole());
            } else {
                ret.setStatus("Failure");
                ret.setMessage("Invalid Username or Password!");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ret;
    }

    public RegisterRequest createUser(RegisterRequest request, long userId){

        RegisterRequest ret = new RegisterRequest();

        try{
            String firstName = request.getFirstName();
            String lastName = request.getLastName();
            String gender = request.getGender();
            String phone = request.getPhone();
            String role = request.getRole();
            String active = request.getActive();
            String email = request.getEmail();



            if(userId > 0){

             Optional<MemberEntity> member = memberRepo.findById(userId);
                MemberEntity members = member.get();
                members.setFirstname(firstName);
                members.setLastname(lastName);
                members.setRole(role);
                members.setEmail(email);
                members.setGender(gender);
                members.setPhone(phone);
                members.setActive(active);
                memberRepo.save(members);
            } else{
                MemberEntity entity = new MemberEntity();
                entity.setFirstname(firstName);
                entity.setLastname(lastName);
                entity.setRole(role);
                entity.setEmail(email);
                entity.setGender(gender);
                entity.setPhone(phone);
                entity.setActive(active);
                memberRepo.save(entity);
            }
            ret.setStatus("Success");
            ret.setMessage("User created Successful");
        } catch (Exception e) {
            ret.setStatus("Failure");
            ret.setMessage(e.getMessage());
            throw new RuntimeException(e);

        }

        return ret;

    }

    public Page<RegisterRequest> getUserList(Pageable pageable) {

        Page<MemberEntity> page = memberRepo.findAll(pageable);

        return page.map(member -> {

            RegisterRequest req = new RegisterRequest();

            req.setFirstName(member.getFirstname());
            req.setLastName(member.getLastname());
            req.setRole(member.getRole());
            req.setActive(member.getActive());
            req.setGender(member.getGender());
            req.setEmail(member.getEmail());

            req.setUserId(member.getUserId());

            return req;
        });
    }

    public RegisterRequest deleteUser(long userId){

        RegisterRequest req = new RegisterRequest();
        try{

            memberRepo.deleteById(userId);
            req.setStatus("Success");
            req.setMessage("User Deleted Successfully");
        }catch (Exception e){
            e.printStackTrace();
            req.setStatus("Failure");
            req.setMessage(e.getMessage());
        }

        return req;
    }

}
