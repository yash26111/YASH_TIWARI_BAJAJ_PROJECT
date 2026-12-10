import { ComponentFixture, TestBed } from '@angular/core/testing';
import { of } from 'rxjs';

import { Customers } from './customers';
import { CustomerService } from '../../services/customer';


describe('Customers', () => {
  let component: Customers;
  let fixture: ComponentFixture<Customers>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Customers],
      providers: [
        {
          provide: CustomerService,
          useValue: {
            getCustomers: () => of([])
          }
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(Customers);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});