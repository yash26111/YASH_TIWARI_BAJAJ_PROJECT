
import {
  Component,
  OnInit,
  ChangeDetectorRef
} from '@angular/core';

import { HttpErrorResponse } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import {
  Customer,
  CustomerService
} from '../../services/customer';

@Component({
  selector: 'app-customers',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './customers.html',
  styleUrl: './customers.css'
})
export class Customers implements OnInit {

  customers: Customer[] = [];
  errorMessage: string = '';

  constructor(
    private customerService: CustomerService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadCustomers();
  }

  loadCustomers(): void {
    this.customerService.getCustomers().subscribe({

      next: (data: Customer[]) => {
        this.customers = data;
        this.errorMessage = '';

        console.log('Customers loaded:', data);

        this.cdr.detectChanges();
      },

      error: (error: HttpErrorResponse) => {
        console.error('Error loading customers:', error);

        this.errorMessage = 'Unable to load customers.';
        this.cdr.detectChanges();
      }

    });
  }
}
