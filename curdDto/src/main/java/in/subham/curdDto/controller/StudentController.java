package in.subham.curdDto.controller;


import in.subham.curdDto.dto.CreateStudentRequestDto;
import in.subham.curdDto.dto.CreateStudentResponseDto;
import in.subham.curdDto.dto.UpdateStudentRequestDto;
import in.subham.curdDto.dto.UpdateStudentResponseDto;
import in.subham.curdDto.entity.Student;
import in.subham.curdDto.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {


    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<CreateStudentResponseDto> creatStudent(
           @Valid @RequestBody CreateStudentRequestDto createStudentRequestDto){


        CreateStudentResponseDto createdStudent = studentService.createStudent(createStudentRequestDto);

        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createdStudent);
    }

    @GetMapping("/get")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@RequestParam Long id){
        CreateStudentResponseDto studentResp = studentService.getStudent(id);

        if (studentResp == null){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }



    @GetMapping("/getAll")
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent(){
        List<CreateStudentResponseDto> studentList = studentService.getAllStudent();

        if (studentList.isEmpty()){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }

    @PutMapping("/update")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(
           @Valid @RequestParam Long id , @RequestBody UpdateStudentRequestDto studentReq){
        UpdateStudentResponseDto studentResp = studentService.updateStudent(id , studentReq);

        if (studentResp == null){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam Long id){
        Boolean isDeleted = studentService.deleteStudent(id);

        if (!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }

    @PatchMapping("/delete-softly/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@RequestParam Long id){
        boolean isDeleted = studentService.deleteStudentSoftly(id);

        if (!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }
}
