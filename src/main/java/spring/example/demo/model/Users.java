package spring.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.apache.catalina.User;

@Entity(name="users")
public class Users {
    @Id
    private int id;
    private String name;
    private String password;

    //its good to have both default and parameterized constructor
    public Users() {

    }
    public Users(int id,String name,String password) {
        this.id = id;
        this.name=name;
        this.password=password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Users{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
