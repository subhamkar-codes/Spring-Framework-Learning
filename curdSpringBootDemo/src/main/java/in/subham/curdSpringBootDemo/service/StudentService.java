package in.subham.curdSpringBootDemo.service;

import in.subham.curdSpringBootDemo.entity.Student;
import in.subham.curdSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //Creat Student
    public Student createStudent(Student studentReq){
        studentReq.setDeleted(false);
       Student studentResp = studentRepository.save(studentReq);
       return studentResp;
    }

    //Get id (Read)
    public  Student getStudent(Long id){
       Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

       if (studentResp.isPresent()){
           return studentResp.get();
       }
       return null;
    }

    //Get All
    public List<Student> getAllStudent(){
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        return  studentList;
    }

    //Update
    public Student updateStudent(Long id , Student studentReq){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if (existingStudent.isEmpty()){
            return null;
        }
        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setDeleted(false);

        return  studentRepository.save(studentToSave);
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

}
