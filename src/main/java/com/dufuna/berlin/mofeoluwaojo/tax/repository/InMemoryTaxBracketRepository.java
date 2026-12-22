package com.dufuna.berlin.mofeoluwaojo.tax.repository;

import com.dufuna.berlin.mofeoluwaojo.tax.model.TaxBracket;

import java.util.ArrayList;
import java.util.List;

public class InMemoryTaxBracketRepository implements TaxBracketRepository {

    private final List<TaxBracket> brackets = new ArrayList<>();

    public InMemoryTaxBracketRepository() {
        // Seed the 5 tax brackets from the reference table
        brackets.add(new TaxBracket(1L, 0, 18200.0, 0.0, 0.0));
        brackets.add(new TaxBracket(2L, 18200, 37000.0, 0.0, 0.19));
        brackets.add(new TaxBracket(3L, 37000, 90000.0, 3571.81, 0.325));
        brackets.add(new TaxBracket(4L, 90000, 180000.0, 20796.49, 0.37));
        brackets.add(new TaxBracket(5L, 180000, null, 54096.12, 0.45));
    }

    @Override
    public List<TaxBracket> findAll() {
        return new ArrayList<>(brackets);
    }

    @Override
    public TaxBracket save(TaxBracket bracket) {
        brackets.add(bracket);
        return bracket;
    }
}