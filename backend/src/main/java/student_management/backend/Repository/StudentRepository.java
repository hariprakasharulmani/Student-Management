package student_management.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import student_management.backend.Entity.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
}
