package spring.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.example.demo.model.Student;
import spring.example.demo.model.Users;

public interface StudentRepository extends JpaRepository<Student,Long>
{
}
