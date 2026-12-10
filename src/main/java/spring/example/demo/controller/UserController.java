package spring.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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


}
