
package com.dufuna.berlin.mofeoluwaojo.lekki;

import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;
import com.dufuna.berlin.mofeoluwaojo.service.MockLekkiPropertyService;

public class MockLekkiPropertyApp {

    public static void main(String[] args) {

<<<<<<< Updated upstream
        // 1. Create a LekkiProperty object
        LekkiProperty property = new LekkiProperty();
=======
        //create multiple LekkiProperty objects using a for loop
        for(int i = 1; i<=5; i++){
            LekkiProperty property = new LekkiProperty();
            property.setPropertyId((long)i);
            property.setAddress(i + " " + "Owen Road, Merridale street west");
            property.setType("Duplex");
            property.setNumberOfBedrooms(7);
            property.setNumberOfSittingRooms(2);
            property.setNumberOfKitchens(2);
            property.setNumberOfToilets(5);
            property.setNumberOfBathrooms(3);
            property.setOwner("Owner" + i);
            property.setDescription("Luxury duplex #" + i);
            property.setValidFrom(LocalDate.now());
            property.setValidTo(LocalDate.now().plusYears(1));
>>>>>>> Stashed changes

        // 2. Create the service object
        MockLekkiPropertyService service = new MockLekkiPropertyService();

        // 3. Save the property
        service.saveProperty(property);

        // 4. Retrieve the property
        service.getProperty(property.getPropertyId());

    }
}
