package com.dufuna.berlin.mofeoluwaojo.tax.model;

/**
 * Represents a progressive income tax bracket.
 */
public class TaxBracket {
    private final Long id;
    private final double minIncome;
    private final Double maxIncome; // null means no upper limit ("or higher")
    private final double baseTax;
    private final double rate;

    public TaxBracket(Long id, double minIncome, Double maxIncome, double baseTax, double rate) {
        this.id = id;
        this.minIncome = minIncome;
        this.maxIncome = maxIncome;
        this.baseTax = baseTax;
        this.rate = rate;
    }

    public Long getId() {
        return id;
    }

    public double getMinIncome() {
        return minIncome;
    }

    public Double getMaxIncome() {
        return maxIncome;
    }

    public double getBaseTax() {
        return baseTax;
    }

    public double getRate() {
        return rate;
    }
}