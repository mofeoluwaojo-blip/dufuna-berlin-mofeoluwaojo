package com.dufuna.berlin.mofeoluwaojo.lekki.repository;

import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimpleLekkiPropertyRepositoryImplTest {

    private SimpleLekkiPropertyRepository repository;

    @BeforeEach
    void setUp() {
        repository = new SimpleLekkiPropertyRepositoryImpl();
    }

    @Test
    void testSaveAndFindById() {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(1L);
        property.setAddress("14 Admiralty Way");

        LekkiProperty saved = repository.save(property);
        assertNotNull(saved);
        assertEquals(1L, repository.findById(1L).getPropertyId());
    }

    @Test
    void testFindAllReturnsEmptyWhenNoneSaved() {
        List<LekkiProperty> properties = repository.findAll();
        assertTrue(properties.isEmpty());
    }

    @Test
    void testUpdateReplacesExistingProperty() {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(1L);
        property.setAddress("Old Address");
        repository.save(property);

        LekkiProperty updated = new LekkiProperty();
        updated.setPropertyId(1L);
        updated.setAddress("New Address");
        repository.update(updated);

        assertEquals("New Address", repository.findById(1L).getAddress());
    }
}