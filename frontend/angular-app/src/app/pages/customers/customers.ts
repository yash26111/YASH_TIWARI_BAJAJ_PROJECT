import {
  Component,
  OnInit,
  ChangeDetectorRef
} from '@angular/core';

import { HttpErrorResponse } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import {
  Customer,
  CustomerService
} from '../../services/customer';

@Component({
  selector: 'app-customers',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './customers.html',
  styleUrl: './customers.css'
})
export class Customers implements OnInit {

  customers: Customer[] = [];

  errorMessage = '';
  successMessage = '';

  newCustomer = {
    fullName: '',
    email: '',
    phone: '',
    monthlyIncome: null as number | null,
    employmentType: ''
  };

  constructor(
    private customerService: CustomerService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadCustomers();
  }

  // Fetch all customers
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

  // Create a new customer
  createCustomer(): void {

    this.errorMessage = '';
    this.successMessage = '';

    // Validate form fields
    if (
      !this.newCustomer.fullName.trim() ||
      !this.newCustomer.email.trim() ||
      !this.newCustomer.phone.trim() ||
      this.newCustomer.monthlyIncome === null ||
      this.newCustomer.monthlyIncome <= 0 ||
      !this.newCustomer.employmentType
    ) {
      this.errorMessage = 'Please enter valid customer details.';
      return;
    }

    // Prepare API payload
    const customerPayload: Customer = {
      fullName: this.newCustomer.fullName.trim(),
      email: this.newCustomer.email.trim(),
      phone: this.newCustomer.phone.trim(),
      monthlyIncome: Number(this.newCustomer.monthlyIncome),
      employmentType: this.newCustomer.employmentType
    };

    // Send POST request
    this.customerService.createCustomer(customerPayload).subscribe({

      next: (response: Customer) => {
        console.log('Customer created:', response);

        this.successMessage = 'Customer created successfully!';

        // Reset form
        this.newCustomer = {
          fullName: '',
          email: '',
          phone: '',
          monthlyIncome: null,
          employmentType: ''
        };

        // Refresh customer list
        this.loadCustomers();
      },

      error: (error: HttpErrorResponse) => {
        console.error('Error creating customer:', error);

        this.errorMessage =
          error.error?.message || 'Unable to create customer.';

        this.cdr.detectChanges();
      }

    });
  }
}