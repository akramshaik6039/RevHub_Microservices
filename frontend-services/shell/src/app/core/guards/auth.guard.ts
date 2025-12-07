import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { CanActivateFn } from '@angular/router';

export const authGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);
  const token = localStorage.getItem('authToken');
  const currentUser = localStorage.getItem('currentUser');
  
  if (token && currentUser) {
    return true;
  }
  
  localStorage.removeItem('authToken');
  localStorage.removeItem('currentUser');
  router.navigate(['/auth/login']);
  return false;
};