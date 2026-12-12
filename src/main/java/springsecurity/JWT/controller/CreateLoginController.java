package springsecurity.JWT.controller;

import springsecurity.JWT.Entity.RegisterRequest;
import springsecurity.JWT.Service.CreateLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = {
        "http://localhost:5173",
        "http://localhost:3000"
})
public class CreateLoginController {

    @Autowired
    private CreateLoginService loginService;
    @PostMapping("/createLogin")
    public RegisterRequest createLogin(RegisterRequest request){
        RegisterRequest ret = loginService.createLogin(request);
        return ret;

    }

    @PostMapping("/login")
    public RegisterRequest login(RegisterRequest request){
        RegisterRequest req = loginService.login(request);
        return req;
    }

    @PostMapping("/createUser")
    public RegisterRequest createUser(@RequestBody RegisterRequest request, @RequestParam("userId") long userId){
        RegisterRequest req = loginService.createUser(request, userId);
        return req;
    }

    @GetMapping("/users")
    public ResponseEntity<Page<RegisterRequest>> getUserList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(
                loginService.getUserList(pageable)
        );
    }

    @DeleteMapping("/deleteUser/{userId}")
    public RegisterRequest deleteUser(@PathVariable("userId") long userId){

        RegisterRequest req = loginService.deleteUser(userId);
        return req;
    }
}
