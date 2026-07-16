package student_management.backend.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import student_management.backend.Entity.Student;
import student_management.backend.Repository.StudentRepository;

import java.util.List;
@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;


    public List<Student> showAllStudent() {
        return repository.findAll();
    }

    public void addnewStudent(Student newstud) {
        repository.save(newstud);
    }
}
