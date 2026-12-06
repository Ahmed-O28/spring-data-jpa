package spring.example.demo.model;
import jakarta.persistence.*;

import java.time.LocalDate;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity(name="student")
@Table(name="student",
        uniqueConstraints = {
                @UniqueConstraint(name = "student_email_unique",columnNames = "email")
        }

)
public class Student{

    @Id
    @SequenceGenerator(
            sequenceName ="student_sequence_1",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator="student_sequence_1"
    )
    @Column(
            name="sid",
            updatable = false
    )
    private Long sid;
    @Column(
            name="name",
            nullable = true,
            columnDefinition = "TEXT"
    )
    private String name;

    @Column(
            name="email",
            nullable = true,
            columnDefinition = "TEXT",
            unique = true
    )
    private String email;

    private LocalDate date;

    @Column(
            name="age",
            nullable = false
    )
    private Integer age;

    public Student(){}

    public Student(String name,String email,LocalDate date,Integer age)
    {
        this.name=name;
        this.email=email;
        this.date=date;
        this.age=age;
    }

    public Long getId() {
        return sid;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDate() {
        return date;
    }

    public Integer getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        this.sid = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + sid +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", date=" + date +
                ", age=" + age +
                '}';
    }
}

