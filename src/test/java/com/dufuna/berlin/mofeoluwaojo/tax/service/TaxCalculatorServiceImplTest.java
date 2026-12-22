package com.dufuna.berlin.mofeoluwaojo.tax.service;

import com.dufuna.berlin.mofeoluwaojo.tax.repository.InMemoryTaxBracketRepository;
import com.dufuna.berlin.mofeoluwaojo.tax.repository.TaxBracketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaxCalculatorServiceImplTest {

    private TaxCalculatorService taxCalculatorService;

    @BeforeEach
    void setUp() {
        TaxBracketRepository repository = new InMemoryTaxBracketRepository();
        taxCalculatorService = new TaxCalculatorServiceImpl(repository);
    }

    @Test
    void testTaxFreeThreshold() {
        assertEquals(0.0, taxCalculatorService.calculateTax(18200));
    }

    @Test
    void testMiddleBracket() {
        // 3571.81 + (50000 - 37000) * 0.325 = 7796.81
        assertEquals(7796.81, taxCalculatorService.calculateTax(50000));
    }

    @Test
    void testTopBracket() {
        // 54096.12 + (200000 - 180000) * 0.45 = 63096.12
        assertEquals(63096.12, taxCalculatorService.calculateTax(200000));
    }

    @Test
    void testNegativeIncomeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> taxCalculatorService.calculateTax(-100));
    }
}