package com.fincore.loan_service.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fincore.loan_service.entity.Loan;
import com.fincore.loan_service.service.LoanService;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "http://localhost:4200")

public class LoanController {

    private final LoanService loanService;

    // Constructor Injection
    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    // CREATE LOAN
    @PostMapping
    public ResponseEntity<Loan> createLoan(@RequestBody Loan loan) {

        Loan savedLoan = loanService.createLoan(loan);

        return new ResponseEntity<>(savedLoan, HttpStatus.CREATED);
    }

    // GET ALL LOANS
    @GetMapping
    public ResponseEntity<List<Loan>> getAllLoans() {

        List<Loan> loans = loanService.getAllLoans();

        return ResponseEntity.ok(loans);
    }

    // GET LOAN BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoanById(@PathVariable Long id) {

        Loan loan = loanService.getLoanById(id);

        return ResponseEntity.ok(loan);
    }

    // UPDATE LOAN
    @PutMapping("/{id}")
    public ResponseEntity<Loan> updateLoan(
            @PathVariable Long id,
            @RequestBody Loan loan) {

        Loan updatedLoan = loanService.updateLoan(id, loan);

        return ResponseEntity.ok(updatedLoan);
    }

    // DELETE LOAN
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Long id) {

        loanService.deleteLoan(id);

        return ResponseEntity.noContent().build();
    }
    // Calculate Loan EMI
@GetMapping("/{id}/emi")
public ResponseEntity<BigDecimal> calculateEMI(
        @PathVariable Long id) {

    BigDecimal emi = loanService.calculateEMI(id);

    return ResponseEntity.ok(emi);
}
}