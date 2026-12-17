package com.example.student;
import io.swagger.v3.oas.annotations.Operation; import io.swagger.v3.oas.annotations.tags.Tag; import java.util.*;
import org.springframework.boot.SpringApplication; import org.springframework.boot.autoconfigure.SpringBootApplication; import org.springframework.web.bind.annotation.*;
@SpringBootApplication
public class StudentApiApplication {
 public static void main(String[] args){SpringApplication.run(StudentApiApplication.class,args);}
 @RestController @RequestMapping("/api/students") @Tag(name="Students",description="Student management endpoints")
 public static class StudentController {
  @GetMapping @Operation(summary="List students",description="Returns sample student records.")
  public List<Map<String,Object>> findAll(){return List.of(Map.of("id",1,"name","Anu","email","anu@example.com"));}
 }
}