package student_management.backend.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Entity
@Component
public class Student {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    int registerNumber;
    String name;
    String department;
    String location;
    boolean dayScholar;
}
