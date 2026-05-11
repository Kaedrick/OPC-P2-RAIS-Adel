import { CommonModule } from '@angular/common';
import { Component, DestroyRef, inject, OnInit } from '@angular/core';
import { RouterModule } from '@angular/router';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { Student } from '../../core/models/Student';
import { StudentService } from '../../core/service/student.service';

@Component({
  selector: 'app-students',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './students.html',
  styleUrl: './students.css'
})
export class Students implements OnInit {
  private studentService = inject(StudentService);
  private destroyRef = inject(DestroyRef);

  students: Student[] = [];
  loading = false;
  errorMessage = '';
  successMessage = '';

  ngOnInit(): void {
    this.loadStudents();
  }

  loadStudents(): void {
    this.loading = true;
    this.errorMessage = '';

    this.studentService.getAll()
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        next: (students) => {
          this.students = students;
          this.loading = false;
        },
        error: (error) => {
          console.error(error);
          this.errorMessage = 'Erreur lors du chargement des étudiants.';
          this.loading = false;
        }
      });
  }

  deleteStudent(id: number): void {
    if (!confirm('Voulez-vous vraiment supprimer cet étudiant ?')) {
      return;
    }

    this.studentService.delete(id)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        next: () => {
          this.successMessage = 'Étudiant supprimé avec succès.';
          this.loadStudents();
        },
        error: (error) => {
          console.error(error);
          this.errorMessage = 'Erreur lors de la suppression de l’étudiant.';
        }
      });
  }
}