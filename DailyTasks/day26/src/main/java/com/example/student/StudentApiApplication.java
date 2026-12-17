package com.example.student;
import java.time.LocalDateTime; import java.util.*; import java.util.concurrent.*; import java.util.concurrent.atomic.AtomicLong;
import org.springframework.boot.SpringApplication; import org.springframework.boot.autoconfigure.SpringBootApplication; import org.springframework.http.HttpStatus; import org.springframework.stereotype.Service; import org.springframework.web.bind.annotation.*;
@SpringBootApplication
public class StudentApiApplication {
 public static void main(String[] args){SpringApplication.run(StudentApiApplication.class,args);}
 public static class Student {private Long id; private String name; private String email; public Student(){} public Long getId(){return id;} public void setId(Long v){id=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;}}
 public static class StudentNotFoundException extends RuntimeException {public StudentNotFoundException(Long id){super("Student not found with id: "+id);}}
 @Service public static class StudentService {
  private final Map<Long,Student> data=new ConcurrentHashMap<>(); private final AtomicLong seq=new AtomicLong();
  public Student create(Student s){s.setId(seq.incrementAndGet());data.put(s.getId(),s);return s;}
  public Student findById(Long id){Student s=data.get(id);if(s==null)throw new StudentNotFoundException(id);return s;}
 }
 @RestControllerAdvice public static class GlobalExceptionHandler {
  @ExceptionHandler(StudentNotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
  public Map<String,Object> handle(StudentNotFoundException ex){return Map.of("timestamp",LocalDateTime.now(),"status",404,"error","Not Found","message",ex.getMessage());}
 }
 @RestController @RequestMapping("/api/students") public static class StudentController {
  private final StudentService service; public StudentController(StudentService service){this.service=service;}
  @PostMapping public Student create(@RequestBody Student s){return service.create(s);}
  @GetMapping("/{id}") public Student findById(@PathVariable Long id){return service.findById(id);}
 }
}