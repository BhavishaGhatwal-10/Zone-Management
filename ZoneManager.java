import java.util.ArrayList;

public class ZoneManager {
    private ArrayList<Zone> zones = new ArrayList<>();

    // Add Zone
    public void addZone(Zone zone) {
        zones.add(zone);
        System.out.println("Zone added successfully!");
    }

    // View All Zones
    public void viewZones() {
        if (zones.isEmpty()) {
            System.out.println("No zones available.");
            return;
        }
        for (Zone z : zones) {
            System.out.println(z);
        }
    }

    // Find Zone by ID
    public Zone findZoneById(int id) {
        for (Zone z : zones) {
            if (z.getId() == id) {
                return z;
            }
        }
        return null;
    }

    // Update Zone
    public void updateZone(int id, String name, String description) {
        Zone z = findZoneById(id);
        if (z != null) {
            z.setName(name);
            z.setDescription(description);
            System.out.println("Zone updated successfully!");
        } else {
            System.out.println("Zone not found.");
        }
    }

    // Delete Zone
    public void deleteZone(int id) {
        Zone z = findZoneById(id);
        if (z != null) {
            zones.remove(z);
            System.out.println("Zone deleted successfully!");
        } else {
            System.out.println("Zone not found.");
        }
    }
}