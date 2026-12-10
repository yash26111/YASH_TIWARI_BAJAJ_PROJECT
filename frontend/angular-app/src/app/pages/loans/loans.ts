import {
  Component,
  OnInit,
  ChangeDetectorRef
} from '@angular/core';

import { CommonModule } from '@angular/common';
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
  imports: [CommonModule],
  templateUrl: './loans.html',
  styleUrl: './loans.css'
})
export class Loans implements OnInit {

  loans: Loan[] = [];
  errorMessage = '';
  loading = false;

  private apiUrl = 'http://localhost:8082/api/loans';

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

    this.cdr.detectChanges();

    this.http.get<Loan[]>(this.apiUrl).subscribe({

      next: (data: Loan[]) => {
        this.loans = data;
        this.loading = false;

        console.log('Loans loaded:', data);

        this.cdr.detectChanges();
      },

      error: (error) => {
        console.error('Error loading loans:', error);

        this.errorMessage =
          'Unable to load loans. Please check Loan Service.';

        this.loading = false;

        this.cdr.detectChanges();
      }

    });
  }
}