package spring.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring.example.demo.model.Users;
import spring.example.demo.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    private UserRepository repo;
    public UserService(UserRepository repo){
        this.repo=repo;
    }


    public List<Users> getusers(){
        return repo.findAll();
    }

    public Users adduser(Users user){
        repo.save(user);
        return user;
    }



}
