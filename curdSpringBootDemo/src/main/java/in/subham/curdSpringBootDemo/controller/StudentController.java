package in.subham.curdSpringBootDemo.controller;


import in.subham.curdSpringBootDemo.entity.Student;
import in.subham.curdSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {


    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> creatStudent(@RequestBody Student student){
        System.out.println("Inside Student Controller");

        Student createdStudent = studentService.createStudent(student);
        System.out.println("ext Student Controller");
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createdStudent);
    }

    //Read Student

    //Update Student

}
