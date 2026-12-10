import { Routes } from '@angular/router';

import { Customers } from './pages/customers/customers';
import { Loans } from './pages/loans/loans';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'customers',
    pathMatch: 'full'
  },
  {
    path: 'customers',
    component: Customers
  },
  {
    path: 'loans',
    component: Loans
  }
];