package spring.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import spring.example.demo.model.Student;
import spring.example.demo.model.UserPrincipal;
import spring.example.demo.model.Users;
import spring.example.demo.repository.UserRepository;


@Service
public class MyUserDetailsService implements UserDetailsService
{


    private UserRepository repo;
    public MyUserDetailsService(UserRepository repo)
    {
        this.repo=repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        Users user = repo.findByName(username);
        if(user==null){
            System.out.println("User not found");
            throw new UsernameNotFoundException("User not found");
        }
        return new UserPrincipal(user);
    }

}
