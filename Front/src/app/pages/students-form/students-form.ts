import { CommonModule } from '@angular/common';
import { Component, DestroyRef, inject, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { StudentCreateDTO, StudentUpdateDTO } from '../../core/models/Student';
import { StudentService } from '../../core/service/student.service';

@Component({
  selector: 'app-student-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './student-form.html',
  styleUrl: './student-form.css'
})
export class StudentForm implements OnInit {
  private formBuilder = inject(FormBuilder);
  private studentService = inject(StudentService);
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private destroyRef = inject(DestroyRef);

  studentForm: FormGroup = new FormGroup({});
  submitted = false;
  loading = false;
  errorMessage = '';
  successMessage = '';

  studentId?: number;
  isEditMode = false;

  ngOnInit(): void {
    this.studentForm = this.formBuilder.group({
      firstname: ['', Validators.required],
      lastname: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      phone: ['']
    });

    const idParam = this.route.snapshot.paramMap.get('id');

    if (idParam) {
      this.studentId = Number(idParam);
      this.isEditMode = true;
      this.loadStudent(this.studentId);
    }
  }

  get form() {
    return this.studentForm.controls;
  }

  loadStudent(id: number): void {
    this.loading = true;
    this.errorMessage = '';

    this.studentService.getById(id)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        next: (student) => {
          this.studentForm.patchValue({
            firstname: student.firstname,
            lastname: student.lastname,
            email: student.email,
            phone: student.phone
          });

          this.loading = false;
        },
        error: (error) => {
          console.error(error);
          this.errorMessage = 'Erreur lors du chargement de l’étudiant.';
          this.loading = false;
        }
      });
  }

  onSubmit(): void {
    this.submitted = true;
    this.errorMessage = '';
    this.successMessage = '';

    if (this.studentForm.invalid) {
      return;
    }

    if (this.isEditMode && this.studentId) {
      this.updateStudent();
    } else {
      this.createStudent();
    }
  }

  createStudent(): void {
    const student: StudentCreateDTO = this.studentForm.value;

    this.loading = true;

    this.studentService.create(student)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        next: () => {
          this.loading = false;
          this.successMessage = 'Étudiant créé avec succès.';
          this.router.navigate(['/students']);
        },
        error: (error) => {
          console.error(error);
          this.loading = false;
          this.errorMessage = this.getServerErrorMessage(error);
        }
      });
  }

  updateStudent(): void {
    if (!this.studentId) {
      return;
    }

    const student: StudentUpdateDTO = this.studentForm.value;

    this.loading = true;

    this.studentService.update(this.studentId, student)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        next: () => {
          this.loading = false;
          this.successMessage = 'Étudiant modifié avec succès.';
          this.router.navigate(['/students']);
        },
        error: (error) => {
          console.error(error);
          this.loading = false;
          this.errorMessage = this.getServerErrorMessage(error);
        }
      });
  }

  onReset(): void {
    this.submitted = false;
    this.errorMessage = '';
    this.successMessage = '';
    this.studentForm.reset();
  }

  private getServerErrorMessage(error: any): string {
    if (error?.error?.message) {
      return error.error.message;
    }

    if (typeof error?.error === 'string') {
      return error.error;
    }

    return 'Erreur serveur.';
  }
}