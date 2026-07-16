package student_management.backend.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import student_management.backend.Entity.Student;
import student_management.backend.Service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "http://localhost:4200/")
public class studentController {

    @Autowired
    private StudentService service;

    @GetMapping("/")
    public List<Student> showAllStudent(){
        return service.showAllStudent();
    }

    @PostMapping("/")
    public void addStudent(@RequestBody Student newStud){
        service.addnewStudent(newStud);
    }

}
