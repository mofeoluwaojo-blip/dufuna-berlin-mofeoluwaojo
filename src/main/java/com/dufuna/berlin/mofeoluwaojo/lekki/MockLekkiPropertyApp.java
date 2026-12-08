package com.dufuna.berlin.mofeoluwaojo.lekki;
import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;
import com.dufuna.berlin.mofeoluwaojo.service.MockLekkiPropertyService;
import com.dufuna.berlin.mofeoluwaojo.service.LekkiPropertyService;
import java.time.LocalDate;
import java.util.List;
public class MockLekkiPropertyApp {

    public static void main(String[] args) {
        LekkiPropertyService service =  new MockLekkiPropertyService();

        //create multiple LekkiProperty objects using a for loop
        for(int i = 1; i<=5; i++){
            LekkiProperty property = new LekkiProperty();
            property.setPropertyId((long)i);
            property.setAddress(i + "Owen Road, Merridale street west");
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

            // Save each property through the service
            service.saveProperty(property);
        }
        LekkiProperty singleProperty = service.getProperty(99L);
        if (singleProperty != null) {
            System.out.println("Found: " + singleProperty.getAddress());
        } else {
            System.out.println("No property found with that ID.");
        }
        // 4. Retrieve a single property using its ID
        System.out.println("\n--- Single Property Retrieved (ID: 3) ---");
        LekkiProperty retrievedProperty = service.getProperty(3L);
        System.out.println(retrievedProperty);

        // 5. Retrieve all saved properties
        System.out.println("\n--- All Saved Properties ---");
        List<LekkiProperty> allProperties = service.getProperties();

        // 6. Print the retrieved property records to the console
        for (LekkiProperty prop : allProperties) {
            System.out.println(prop);
        }
    }

}
