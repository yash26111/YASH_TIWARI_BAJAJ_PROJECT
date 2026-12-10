package com.fincore.loan_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.util.List;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.math.MathContext;

import com.fincore.loan_service.entity.Loan;
import com.fincore.loan_service.repository.LoanRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final RestClient restClient;

    public LoanService(LoanRepository loanRepository, RestClient restClient) {
        this.loanRepository = loanRepository;
        this.restClient = restClient;
    }

    // Verify customer through Customer Service
    private void validateCustomer(Long customerId) {

        try {
            restClient.get()
                    .uri("/api/customers/{id}", customerId)
                    .retrieve()
                    .toBodilessEntity();

        } catch (HttpClientErrorException.NotFound ex) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer not found with ID: " + customerId
            );

        } catch (ResourceAccessException ex) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Customer Service is unavailable"
            );
        }
    }

    // CREATE LOAN
    public Loan createLoan(Loan loan) {

        validateCustomer(loan.getCustomerId());

        return loanRepository.save(loan);
    }

    // GET ALL LOANS
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    // GET LOAN BY ID
    public Loan getLoanById(Long id) {

        return loanRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Loan not found with ID: " + id
                ));
    }

    // DELETE LOAN
    public void deleteLoan(Long id) {
        loanRepository.deleteById(id);
    }

    // UPDATE LOAN
    public Loan updateLoan(Long id, Loan updatedLoan) {

        Loan existingLoan = getLoanById(id);
        validateCustomer(updatedLoan.getCustomerId());

        existingLoan.setCustomerId(updatedLoan.getCustomerId());
        existingLoan.setLoanAmount(updatedLoan.getLoanAmount());
        existingLoan.setInterestRate(updatedLoan.getInterestRate());
        existingLoan.setTenureMonths(updatedLoan.getTenureMonths());
        existingLoan.setLoanType(updatedLoan.getLoanType());
        existingLoan.setLoanStatus(updatedLoan.getLoanStatus());

        return loanRepository.save(existingLoan);
    }

    // CALCULATE EMI
    public BigDecimal calculateEMI(Long loanId) {

        Loan loan = getLoanById(loanId);

        BigDecimal principal = loan.getLoanAmount();

        BigDecimal monthlyRate = loan.getInterestRate()
                .divide(BigDecimal.valueOf(1200), MathContext.DECIMAL128);

        int months = loan.getTenureMonths();

        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
            return principal.divide(
                    BigDecimal.valueOf(months),
                    2,
                    RoundingMode.HALF_UP
            );
        }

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
