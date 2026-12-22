package com.dufuna.berlin.mofeoluwaojo.service;

import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;
import java.util.List;

public interface LekkiPropertyService {

    void saveProperty(LekkiProperty property);

    LekkiProperty getProperty(Long propertyId);

    List<LekkiProperty> getProperties();

    LekkiProperty updateProperty(LekkiProperty property);
}
