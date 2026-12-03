package com.dufuna.berlin.mofeoluwaojo.practice;
import com.dufuna.berlin.mofeoluwaojo.model.LekkiProperty;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class CollectionsPracticeDemo {
    public static void main(String[] args) {

        // Create sample LekkiProperty objects using your model's fields
        LekkiProperty property1 = createProperty(
                103L, "14 Admiralty Way, Lekki Phase 1", "Duplex",
                4, 2, 1, 4, 5, "Tunde Bakare",
                "Waterfront detached duplex", LocalDate.now(), LocalDate.now().plusYears(1)
        );

        LekkiProperty property2 = createProperty(
                101L, "22 Chevron Drive, Lekki", "Bungalow",
                3, 1, 1, 3, 4, "Amaka Okafor",
                "Newly renovated family bungalow", LocalDate.now(), LocalDate.now().plusMonths(6)
        );

        LekkiProperty property3 = createProperty(
                102L, "8 Ikate Elegushi Road, Lekki", "Flat",
                2, 1, 1, 2, 3, "Chidi Nwosu",
                "Serviced luxury apartment", LocalDate.now(), LocalDate.now().plusYears(2)
        );

        // Duplicate property with same propertyId (101L) to test Set uniqueness
        LekkiProperty duplicateProperty2 = createProperty(
                101L, "22 Chevron Drive, Lekki", "Bungalow",
                3, 1, 1, 3, 4, "Amaka Okafor",
                "Duplicate entry with same ID", LocalDate.now(), LocalDate.now().plusMonths(6)
        );


        // ============================================================
        // 1. LIST (ArrayList) - Ordered & allows duplicates
        // ============================================================
        System.out.println("=== 1. LIST (ArrayList) ===");
        List<LekkiProperty> propertyList = new ArrayList<>();
        propertyList.add(property1);
        propertyList.add(property2);
        propertyList.add(property3);
        propertyList.add(duplicateProperty2); // ArrayList allows duplicates

        System.out.println("Total properties in ArrayList (includes duplicate): " + propertyList.size());
        System.out.println("First property in list (index 0): " + propertyList.get(0).getAddress());

        System.out.println("Looping through ArrayList:");
        for (LekkiProperty prop : propertyList) {
            System.out.println(" - ID: " + prop.getPropertyId() + " | " + prop.getType() + " at " + prop.getAddress());
        }


        // ============================================================
        // 2. SET (HashSet & TreeSet) - Unique elements only (no duplicates)
        // ============================================================
        System.out.println("\n=== 2. SET (HashSet & TreeSet) ===");

        // HashSet uses LekkiProperty.equals() & hashCode() (based on propertyId) to block duplicates
        Set<LekkiProperty> uniqueProperties = new HashSet<>(propertyList);
        System.out.println("Total properties in HashSet (duplicate ID 101L removed): " + uniqueProperties.size());
        for (LekkiProperty prop : uniqueProperties) {
            System.out.println(" - HashSet item: ID=" + prop.getPropertyId() + ", Owner=" + prop.getOwner());
        }

        // TreeSet sorts elements using a Comparator (sorted by propertyId ascending)
        Set<LekkiProperty> sortedProperties = new TreeSet<LekkiProperty>(Comparator.comparing(LekkiProperty::getPropertyId));
        sortedProperties.addAll(uniqueProperties);

        System.out.println("\nTreeSet (unique & sorted by propertyId):");
        for (LekkiProperty prop : sortedProperties) {
            System.out.println(" - Sorted ID: " + prop.getPropertyId()
                    + " | Bedrooms: " + prop.getNumberOfBedrooms()
                    + " | Address: " + prop.getAddress());
        }


        // ============================================================
        // 3. MAP (HashMap) - Key-Value pairs (keyed by propertyId)
        // ============================================================
        System.out.println("\n=== 3. MAP (HashMap) ===");
        Map<Long, LekkiProperty> propertyMap = new HashMap<>();
        propertyMap.put(property1.getPropertyId(), property1);
        propertyMap.put(property2.getPropertyId(), property2);
        propertyMap.put(property3.getPropertyId(), property3);

        // Direct lookup by propertyId
        Long searchId = 102L;
        LekkiProperty foundProperty = propertyMap.get(searchId);
        System.out.println("Lookup propertyId " + searchId + ": "
                + foundProperty.getType() + " owned by " + foundProperty.getOwner()
                + " (" + foundProperty.getDescription() + ")");

        System.out.println("All entries in HashMap:");
        for (Map.Entry<Long, LekkiProperty> entry : propertyMap.entrySet()) {
            System.out.println(" - Key [" + entry.getKey() + "] -> " + entry.getValue().getAddress());
        }


        // ============================================================
        // 4. QUEUE (LinkedList) - First-In, First-Out (FIFO)
        // ============================================================
        System.out.println("\n=== 4. QUEUE (LinkedList - FIFO Inspection Queue) ===");
        Queue<LekkiProperty> inspectionQueue = new LinkedList<>();
        inspectionQueue.offer(property1);
        inspectionQueue.offer(property2);
        inspectionQueue.offer(property3);

        System.out.println("Properties queued for inspection: " + inspectionQueue.size());
        System.out.println("Next property to inspect (peek): " + inspectionQueue.peek().getAddress());

        LekkiProperty inspected = inspectionQueue.poll();
        System.out.println("Inspected and removed (poll): ID=" + inspected.getPropertyId() + " (" + inspected.getAddress() + ")");
        System.out.println("Remaining properties in queue: " + inspectionQueue.size());
    }

    // Helper method to build LekkiProperty instances cleanly
    private static LekkiProperty createProperty(
            Long id, String address, String type,
            int bedrooms, int sittingRooms, int kitchens, int bathrooms, int toilets,
            String owner, String description, LocalDate validFrom, LocalDate validTo) {

        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(id);
        property.setAddress(address);
        property.setType(type);
        property.setNumberOfBedrooms(bedrooms);
        property.setNumberOfSittingRooms(sittingRooms);
        property.setNumberOfKitchens(kitchens);
        property.setNumberOfBathrooms(bathrooms);
        property.setNumberOfToilets(toilets);
        property.setOwner(owner);
        property.setDescription(description);
        property.setValidFrom(validFrom);
        property.setValidTo(validTo);
        return property;
    }

}