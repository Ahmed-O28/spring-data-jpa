package spring.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import spring.example.demo.model.Users;
import spring.example.demo.repository.UserRepository;

import java.util.List;

@Service
public class UserService {
    private UserRepository repo;

    @Autowired
    private JWTService jwtService;
    @Autowired
    private AuthenticationManager authman;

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

    public String verify(Users user)
    {
        //giving a box(user obj) without stamp and getting that box with stamp
        Authentication authentication =
                authman.authenticate(
                        new UsernamePasswordAuthenticationToken
                                (
                                        user.getName(),
                                        user.getPassword()
                                )
                );
        if(authentication.isAuthenticated()){
            return jwtService.generateToken(user.getName());
        }
        else{
            return "fail";
        }

    }



}
