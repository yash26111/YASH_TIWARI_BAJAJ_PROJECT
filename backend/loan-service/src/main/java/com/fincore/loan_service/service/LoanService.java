package com.fincore.loan_service.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.fincore.loan_service.entity.Loan;
import com.fincore.loan_service.repository.LoanRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.math.MathContext;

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
// Calculate Monthly EMI
public BigDecimal calculateEMI(Long loanId) {

    Loan loan = getLoanById(loanId);

    BigDecimal principal = loan.getLoanAmount();

    // Annual interest rate converted to monthly rate
    BigDecimal monthlyRate = loan.getInterestRate()
            .divide(BigDecimal.valueOf(1200), MathContext.DECIMAL128);

    int months = loan.getTenureMonths();

    // Handle zero interest rate
    if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
        return principal.divide(
                BigDecimal.valueOf(months),
                2,
                RoundingMode.HALF_UP
        );
    }

    // EMI Formula
    BigDecimal onePlusRate = BigDecimal.ONE.add(monthlyRate);

    BigDecimal power = onePlusRate.pow(months, MathContext.DECIMAL128);

    BigDecimal numerator = principal
            .multiply(monthlyRate)
            .multiply(power);

    BigDecimal denominator = power.subtract(BigDecimal.ONE);

    return numerator.divide(
            denominator,
            2,
            RoundingMode.HALF_UP
    );
}
}
