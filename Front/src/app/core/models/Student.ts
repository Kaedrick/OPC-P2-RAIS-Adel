export interface Student {
  id: number;
  firstname: string;
  lastname: string;
  email: string;
  phone: string;
}

export interface StudentCreateDTO {
  firstname: string;
  lastname: string;
  email: string;
  phone: string;
}

export interface StudentUpdateDTO {
  firstname: string;
  lastname: string;
  email: string;
  phone: string;
}