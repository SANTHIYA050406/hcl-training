package com.example.student;
import jakarta.validation.Valid; import jakarta.validation.constraints.*;
import org.springframework.boot.SpringApplication; import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*;
@SpringBootApplication
public class StudentApiApplication {
 public static void main(String[] args){SpringApplication.run(StudentApiApplication.class,args);}
 public static class StudentRequest {
  @NotBlank(message="Name is required") private String name;
  @NotBlank @Email(message="Enter a valid email") private String email;
  @Min(value=16,message="Age must be at least 16") private int age;
  public String getName(){return name;} public void setName(String v){name=v;}
  public String getEmail(){return email;} public void setEmail(String v){email=v;}
  public int getAge(){return age;} public void setAge(int v){age=v;}
 }
 @RestController @RequestMapping("/api/students")
 public static class StudentController {
  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public StudentRequest create(@Valid @RequestBody StudentRequest request){return request;}
 }
}