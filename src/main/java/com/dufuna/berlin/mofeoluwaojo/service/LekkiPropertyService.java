package com.dufuna.berlin.mofeoluwaojo.service;

import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;

import java.util.List;

public interface LekkiPropertyService {

    LekkiProperty saveProperty(LekkiProperty property);

    LekkiProperty getProperty(Long propertyId);

    List<LekkiProperty> getProperties();
}
