import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { StudentService } from '../services/student.service';
import { Student } from '../models/student';

@Component({
  selector: 'app-students',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './students.html',
  styleUrl: './students.css'
})
export class Students implements OnInit {

  students: Student[] = [];

  constructor(private studentService: StudentService) {}

  ngOnInit(): void {

    this.studentService.getStudents().subscribe({
      next: (data) => {
        console.log('Students:', data);
        this.students = data;
      },

      error: (error) => {
        console.error('Error fetching students:', error);
      }
    });

  }
}