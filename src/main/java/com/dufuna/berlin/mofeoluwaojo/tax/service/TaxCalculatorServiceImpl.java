package com.dufuna.berlin.mofeoluwaojo.tax.service;

import com.dufuna.berlin.mofeoluwaojo.tax.model.TaxBracket;
import com.dufuna.berlin.mofeoluwaojo.tax.repository.TaxBracketRepository;

import java.util.Comparator;
import java.util.List;

public class TaxCalculatorServiceImpl implements TaxCalculatorService {

    private final TaxBracketRepository taxBracketRepository;

    // Constructor-based Dependency Injection
    public TaxCalculatorServiceImpl(TaxBracketRepository taxBracketRepository) {
        this.taxBracketRepository = taxBracketRepository;
    }

    @Override
    public double calculateTax(double taxableIncome) {
        if (taxableIncome < 0) {
            throw new IllegalArgumentException("Taxable income cannot be negative");
        }

        List<TaxBracket> brackets = taxBracketRepository.findAll();
        TaxBracket applicableBracket = brackets.stream()
                .filter(b -> taxableIncome >= b.getMinIncome())
                .max(Comparator.comparingDouble(TaxBracket::getMinIncome))
                .orElseThrow(() -> new IllegalStateException("No tax bracket found for income: " + taxableIncome));

        double tax = applicableBracket.getBaseTax()
                + (taxableIncome - applicableBracket.getMinIncome()) * applicableBracket.getRate();

        return Math.round(tax * 100.0) / 100.0;
    }
}