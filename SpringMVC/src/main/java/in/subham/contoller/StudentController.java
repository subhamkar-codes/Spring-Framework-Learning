package in.subham.contoller;

import in.subham.entity.Student;
import in.subham.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> creatStudent(@RequestBody Student studentReq){
            Student studentResp = studentService.createStudent(studentReq);

            return ResponseEntity.ok(studentResp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable("id") Long id){

      Student studentResp = studentService.getStudent(id);

      if (studentResp == null){
          return ResponseEntity.notFound().build();
      }
        return ResponseEntity.ok(studentResp);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudent(){

        List<Student> studentResp = studentService.getAllStudent();

        return ResponseEntity.ok(studentResp);
    }

}
