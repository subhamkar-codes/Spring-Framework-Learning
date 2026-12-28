package in.subham.curdDto.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDto {

    @NotBlank(message = "name cannot be empty")
    @Size(min = 2, max = 50, message ="Student name must be 2 to 50 char long")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 18 , message = "Student Must be at least 18 years Old ")
    private Integer age;

    @NotNull(message = "RollNo is required")
    private Integer rollNo;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    @NotBlank(message = "Subject is required")
    private String subject;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
