package in.subham.curdDto.repository;

import in.subham.curdDto.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
    Optional<Student>findByIdAndDeletedIsFalse(Long id);

    List<Student>findByDeletedIsFalse();
}
