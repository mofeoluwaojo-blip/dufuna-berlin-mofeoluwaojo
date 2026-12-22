package com.dufuna.berlin.mofeoluwaojo.lekki.repository;
import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimpleLekkiPropertyRepositoryImpl implements SimpleLekkiPropertyRepository{

    private final Map<Long, LekkiProperty> propertyStorage = new HashMap<>();

    @Override
    public LekkiProperty save(LekkiProperty property) {
        if (property == null || property.getPropertyId() == null) {
            throw new IllegalArgumentException("Property and Property ID must not be null");
        }
        propertyStorage.put(property.getPropertyId(), property);
        return property;
    }

    @Override
    public LekkiProperty findById(Long propertyId) {
        return propertyStorage.get(propertyId);
    }

    @Override
    public List<LekkiProperty> findAll() {
        // Returns a new ArrayList of all values (returns an empty list if propertyStorage is empty)
        return new ArrayList<>(propertyStorage.values());
    }

    @Override
    public LekkiProperty update(LekkiProperty property) {
        if (property == null || property.getPropertyId() == null) {
            throw new IllegalArgumentException("Property and Property ID must not be null");
        }
        if (propertyStorage.containsKey(property.getPropertyId())) {
            propertyStorage.put(property.getPropertyId(), property);
            return property;
        }
        return null;
    }
}
