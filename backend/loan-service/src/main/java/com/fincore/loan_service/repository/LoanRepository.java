package com.fincore.loan_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fincore.loan_service.entity.Loan;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

}
