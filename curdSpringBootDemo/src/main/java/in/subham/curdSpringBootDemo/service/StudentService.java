package in.subham.curdSpringBootDemo.service;

import in.subham.curdSpringBootDemo.entity.Student;
import in.subham.curdSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq){

        Student studentResp = StudentRepository.saveStudent(studentReq);
        System.out.println("ext Student Service");
       return studentResp;
    }
}
