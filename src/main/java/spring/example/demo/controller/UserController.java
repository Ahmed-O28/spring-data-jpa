package spring.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import spring.example.demo.model.Users;
import spring.example.demo.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api")
@Component
public class UserController {
    @Autowired
    private UserService service;
    @GetMapping("/getusers")
    public List<Users> getusers()
    {
        return service.getusers();
    }

    private BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(12);
    @PostMapping("/register")
    public Users adduser(@RequestBody Users user)
    {
        user.setPassword(bcrypt.encode(user.getPassword()));
        service.adduser(user);
        return user;
    }
    @PostMapping("/login")
    public String login(@RequestBody Users user){
        System.out.println(user);
        return service.verify(user);
    }


}
