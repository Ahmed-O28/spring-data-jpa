package spring.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import spring.example.demo.model.Student;
import spring.example.demo.service.StudentService;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController
{

    public final StudentService studentService;
    public StudentController(StudentService studentService)
    {
        this.studentService=studentService;

    }

    @GetMapping("/getstudents")
    public List<Student> getStudents()
    {

        return studentService.getStudents();

    }

    @GetMapping("/getbyid/{id}")
    public Student getbyid(@PathVariable Long id)
    {
        return studentService.getbyid(id);
    }

    @DeleteMapping("/deletebyid/{id}")
    public String delete(@PathVariable Long id){
        return studentService.delete(id);
    }

    @PostMapping("/addstudent")
    public Student add(@RequestBody Student std){
        return studentService.add(std);
    }

    @PutMapping("/modify/{id}")
    public String modify(@RequestBody Student modified, @PathVariable Long id){
        System.out.println("Age received by controller: " + modified.getAge());
        System.out.println(modified);
        return studentService.modify(modified,id);

    }

}
