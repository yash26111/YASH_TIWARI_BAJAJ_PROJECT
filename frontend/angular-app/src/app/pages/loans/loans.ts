import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

interface Loan {
  id: number;
  customerId: number;
  loanAmount: number;
  interestRate: number;
  tenureMonths: number;
  loanType: string;
  loanStatus: string;
  applicationDate: string;
}

@Component({
  selector: 'app-loans',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './loans.html',
  styleUrl: './loans.css'
})
export class Loans implements OnInit {

  loans: Loan[] = [];
  loading = false;
  errorMessage = '';
  successMessage = '';

  private apiUrl = 'http://localhost:8082/api/loans';

  newLoan = {
    customerId: null as number | null,
    loanAmount: null as number | null,
    interestRate: 10.5,
    tenureMonths: 12,
    loanType: 'PERSONAL'
  };

  constructor(
    private http: HttpClient,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadLoans();
  }

  loadLoans(): void {
    this.loading = true;
    this.errorMessage = '';

    this.http.get<Loan[]>(this.apiUrl).subscribe({
      next: (data) => {
        this.loans = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error(error);
        this.errorMessage = 'Unable to load loans.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  createLoan(): void {
    this.errorMessage = '';
    this.successMessage = '';

    if (
      !this.newLoan.customerId ||
      !this.newLoan.loanAmount ||
      this.newLoan.loanAmount <= 0 ||
      this.newLoan.interestRate < 0 ||
      this.newLoan.tenureMonths <= 0
    ) {
      this.errorMessage = 'Please enter valid loan details.';
      return;
    }

    const payload = {
      ...this.newLoan,
      loanStatus: 'PENDING',
      applicationDate: new Date().toISOString().split('T')[0]
    };

    this.http.post<Loan>(this.apiUrl, payload).subscribe({
      next: () => {
        this.successMessage = 'Loan application created successfully!';

        this.newLoan = {
          customerId: null,
          loanAmount: null,
          interestRate: 10.5,
          tenureMonths: 12,
          loanType: 'PERSONAL'
        };

        this.loadLoans();
      },
      error: (error) => {
        console.error(error);
        this.errorMessage = 'Unable to create loan application.';
      }
    });
  }
}