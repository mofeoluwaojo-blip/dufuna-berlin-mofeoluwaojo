package com.dufuna.berlin.mofeoluwaojo.service;

import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;
import com.dufuna.berlin.mofeoluwaojo.lekki.repository.SimpleLekkiPropertyRepository;
import com.dufuna.berlin.mofeoluwaojo.lekki.repository.SimpleLekkiPropertyRepositoryImpl;
import java.util.List;

public class MockLekkiPropertyService implements LekkiPropertyService {



    private final SimpleLekkiPropertyRepository repository = new SimpleLekkiPropertyRepositoryImpl();
    @Override
    public LekkiProperty saveProperty(LekkiProperty property) {
        System.out.println("MockLekkiPropertyService.saveProperty called");
        return repository.save(property);
    }

    @Override
    public LekkiProperty getProperty(Long propertyId) {
        System.out.println("MockLekkiPropertyService.getProperty called");
        return repository.findById(propertyId);
    }
    @Override
    public List<LekkiProperty> getProperties(){
        System.out.println("MockLekkiPropeertyService.getProperties called");
        return repository.findAll();

    }

}
