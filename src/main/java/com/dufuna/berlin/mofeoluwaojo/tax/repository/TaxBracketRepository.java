package com.dufuna.berlin.mofeoluwaojo.tax.repository;

import com.dufuna.berlin.mofeoluwaojo.tax.model.TaxBracket;
import java.util.List;

public interface TaxBracketRepository {
    List<TaxBracket> findAll();
    TaxBracket save(TaxBracket bracket);
}
