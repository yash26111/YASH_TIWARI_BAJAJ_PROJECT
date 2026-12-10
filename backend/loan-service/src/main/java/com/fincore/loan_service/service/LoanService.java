package com.fincore.loan_service.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.fincore.loan_service.entity.Loan;
import com.fincore.loan_service.repository.LoanRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public Loan createLoan(Loan loan) {
        return loanRepository.save(loan);
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Loan getLoanById(Long id) {

    return loanRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Loan not found with ID: " + id
            ));
}

    public void deleteLoan(Long id) {
        loanRepository.deleteById(id);
    }

    public Loan updateLoan(Long id, Loan updatedLoan) {

    Loan existingLoan = getLoanById(id);

    existingLoan.setCustomerId(updatedLoan.getCustomerId());
    existingLoan.setLoanAmount(updatedLoan.getLoanAmount());
    existingLoan.setInterestRate(updatedLoan.getInterestRate());
    existingLoan.setTenureMonths(updatedLoan.getTenureMonths());
    existingLoan.setLoanType(updatedLoan.getLoanType());
    existingLoan.setLoanStatus(updatedLoan.getLoanStatus());

    return loanRepository.save(existingLoan);
}
}
