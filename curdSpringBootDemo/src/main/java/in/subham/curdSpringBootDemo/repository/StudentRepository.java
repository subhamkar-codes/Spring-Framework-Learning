package in.subham.curdSpringBootDemo.repository;

import in.subham.curdSpringBootDemo.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {

    public static Student saveStudent(Student studentReq){
        //save to DB
        System.out.println("Inside Student Repository");
        System.out.println("ext Student Repository");
        Student s1 = new Student();

        s1.setName("Subham");
        s1.setAge(28);
        s1.setEmail("subham@gmail.com");
        s1.setRollNo(101);
        s1.setSubject("Spring Framework");

        return s1;
    }
}
