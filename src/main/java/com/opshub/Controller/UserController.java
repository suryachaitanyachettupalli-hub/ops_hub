package com.opshub.Controller;
import com.opshub.Service.UserService;
import com.opshub.Entity.User;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }
    @PostMapping("/register")
    public User registerUser(@RequestBody User user){
        return userService.registerUser(user);
    }
    @GetMapping("/{email}")
    public User retrieveUser(@PathVariable String email){
        return userService.getUserByEmail(email);
    }
}
