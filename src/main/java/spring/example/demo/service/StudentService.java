package spring.example.demo.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import spring.example.demo.model.Student;
import spring.example.demo.repository.StudentRepository;

import javax.swing.text.html.Option;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService
{

    public final StudentRepository repo;
    public StudentService(StudentRepository repo){
        this.repo=repo;
    }

    //including a logging mechanism here whenever this getstudents method executed
    public List<Student> getStudents()
    {

        return repo.findAll();
    }
    public Student getbyid(Long id){
        return repo.getById(id);
    }
    public String delete(Long id){
        repo.deleteById(id);
        return "Student deleted successfully";
    }
    public Student add(Student std){
        repo.save(std);
        return std;
    }
    public String modify(Student std,Long id){
            Student existing = repo.getById(id);
            existing.setName(std.getName());
            existing.setEmail(std.getEmail());
            existing.setDate(std.getDate());
            System.out.println("The age stored in the database:"+existing.getAge());
            System.out.println("The age from the postman:"+std.getAge());
            existing.setAge(std.getAge());

            repo.save(existing);
            return "Student modified Successfully";


    }
}
