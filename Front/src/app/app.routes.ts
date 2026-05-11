import { Routes } from '@angular/router';
import { Login } from './pages/login/login';
import { RegisterComponent } from './pages/register/register.component';
import { Students } from './pages/students/students';
import { StudentDetail } from './pages/students-detail/students-detail';
import { StudentForm } from './pages/students-form/students-form';
import { authGuard } from './core/service/auth.guard';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },
  {
    path: 'login',
    component: Login
  },
  {
    path: 'register',
    component: RegisterComponent
  },
  {
    path: 'students',
    component: Students,
    canActivate: [authGuard]
  },
  {
    path: 'students/new',
    component: StudentForm,
    canActivate: [authGuard]
  },
  {
    path: 'students/:id',
    component: StudentDetail,
    canActivate: [authGuard]
  },
  {
    path: 'students/:id/edit',
    component: StudentForm,
    canActivate: [authGuard]
  },
  {
    path: '**',
    redirectTo: 'login'
  }
];