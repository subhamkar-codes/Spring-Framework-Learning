package in.subham.curdDto.service;

import in.subham.curdDto.dto.CreateStudentRequestDto;
import in.subham.curdDto.dto.CreateStudentResponseDto;
import in.subham.curdDto.dto.UpdateStudentRequestDto;
import in.subham.curdDto.dto.UpdateStudentResponseDto;
import in.subham.curdDto.entity.Student;
import in.subham.curdDto.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //Creat Student
    public CreateStudentResponseDto createStudent(CreateStudentRequestDto createStudentRequestDto){
       Student student = mapToEntity(createStudentRequestDto);

       student.setCreatedAt(LocalDateTime.now());
       student.setUpdatedAt(LocalDateTime.now());

      Student studentResp = studentRepository.save(student);

      return mapToDto(studentResp);

    }

    //Get id (Read)
    public  CreateStudentResponseDto getStudent(Long id){
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

        if (studentResp.isPresent()){
            return mapToDto(studentResp.get());
        }
        return null;
    }

    //Get All
    public List<CreateStudentResponseDto> getAllStudent(){
        List<Student> studentList = studentRepository.findByDeletedIsFalse();


        return  studentList.stream()
                .map(this::mapToDto)
                .toList();
    }

    //Update
    public UpdateStudentResponseDto updateStudent(
            Long id , UpdateStudentRequestDto studentReq){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if (existingStudent.isEmpty()){
            return null;
        }
        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setDeleted(false);
        studentToSave.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(studentToSave);

        return mapToUpdateDto(savedStudent);
    }

    //Hard Delete (Permanent Delete)
    public Boolean deleteStudent(Long id){
        Boolean isStudent = studentRepository.existsById(id);
        if (!isStudent){
            return false;
        }
        studentRepository.deleteById(id);

        return true;
    }

    //Soft Delete (Mark as Deleted)
    public boolean deleteStudentSoftly(Long id){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);


        if (existingStudent.isEmpty()){
            return false;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setDeleted(true);

        studentRepository.save(studentToSave);

        return true;
    }


    private Student mapToEntity(CreateStudentRequestDto createStudentRequestDto){
        Student student = new Student();
        student.setName(createStudentRequestDto.getName());
        student.setAge(createStudentRequestDto.getAge());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setRollNo(createStudentRequestDto.getRollNo());
        student.setSubject(createStudentRequestDto.getSubject());

        student.setDeleted(false);

        return student;
    }

    private CreateStudentResponseDto mapToDto(Student student){
        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();
        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student Saved Successfully");
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());


        return responseDto;
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student){
        UpdateStudentResponseDto responseDto = new UpdateStudentResponseDto();
        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student Updated Successfully");
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }

}
