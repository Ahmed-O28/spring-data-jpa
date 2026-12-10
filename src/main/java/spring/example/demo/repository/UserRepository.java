package spring.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.example.demo.model.Users;

public interface UserRepository extends JpaRepository<Users,String>
{

    Users findByName(String name);
}

