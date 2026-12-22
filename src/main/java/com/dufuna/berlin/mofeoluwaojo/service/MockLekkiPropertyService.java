package com.dufuna.berlin.mofeoluwaojo.service;

import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;
<<<<<<< Updated upstream

public class MockLekkiPropertyService implements LekkiPropertyService {

=======
import com.dufuna.berlin.mofeoluwaojo.lekki.repository.SimpleLekkiPropertyRepository;
import com.dufuna.berlin.mofeoluwaojo.lekki.repository.SimpleLekkiPropertyRepositoryImpl;

import java.util.List;

public class MockLekkiPropertyService implements LekkiPropertyService {

    private final SimpleLekkiPropertyRepository repository;

    // No-arg constructor for normal application use
    public MockLekkiPropertyService() {
        this.repository = new SimpleLekkiPropertyRepositoryImpl();
    }

    // Constructor dependency injection for easier testing
    public MockLekkiPropertyService(SimpleLekkiPropertyRepository repository) {
        this.repository = repository;
    }

>>>>>>> Stashed changes
    @Override
    public void saveProperty(LekkiProperty property) {
        System.out.println("MockLekkiPropertyService.saveProperty called");
    }

    @Override
    public LekkiProperty getProperty(Long propertyId) {
        System.out.println("MockLekkiPropertyService.getProperty called");
        return null;
    }
<<<<<<< Updated upstream
=======

    @Override
    public List<LekkiProperty> getProperties() {
        System.out.println("MockLekkiPropertyService.getProperties called");
        return repository.findAll();

    }

    @Override
    public LekkiProperty updateProperty(LekkiProperty property) {
        System.out.println("MockLekkiPropertyService.updateProperty called");
        return repository.update(property);
    }

>>>>>>> Stashed changes
}
