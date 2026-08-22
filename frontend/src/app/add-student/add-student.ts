import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { StudentService } from '../services/student.service';
import { Student } from '../models/student';
import { Router } from '@angular/router';
@Component({
  selector: 'app-add-student',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './add-student.html',
  styleUrl: './add-student.css'
})
export class AddStudent {

  student: Student = {
    registerNumber: 0,
    name: '',
    department: '',
    location: '',
    dayScholar: false
  };

  constructor(
  private studentService: StudentService,
  private router: Router
) {}

  addStudent() {

  this.studentService.addStudent(this.student)
    .subscribe({

      next: (response) => {

        console.log('Student added:', response);

        alert('Student added successfully!');

        this.router.navigate(['/students']);

      },

      error: (error) => {

        console.error('Error adding student:', error);

        alert('Failed to add student');

      }

    });

}
}