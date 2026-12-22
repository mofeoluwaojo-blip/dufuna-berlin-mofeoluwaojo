package com.dufuna.berlin.mofeoluwaojo.service;

import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;

public interface LekkiPropertyService {

    void saveProperty(LekkiProperty property);

    LekkiProperty getProperty(Long propertyId);

<<<<<<< Updated upstream
=======
    List<LekkiProperty> getProperties();

    LekkiProperty updateProperty(LekkiProperty property);
>>>>>>> Stashed changes
}
