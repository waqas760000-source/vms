import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RentalManagement {
    private final List<Vehicle> fleet = new ArrayList<>();

    /** Add a new vehicle to the collection */
    public void addVehicle(Vehicle v) {
        fleet.add(v);
    }

    /** Return a list of vehicles that are currently available */
    public List<Vehicle> getAvailableVehicles() {
        return fleet.stream()
                    .filter(Vehicle::isAvailable)
                    .collect(Collectors.toList());
    }

    /** Search by exact name or brand (case‑insensitive) */
    public List<Vehicle> search(String query) {
        String q = query.toLowerCase();
        return fleet.stream()
                .filter(v -> v.getName().toLowerCase().contains(q) ||
                             v.getBrand().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    /** Rent a vehicle by its index in the *available* list */
    public boolean rentVehicle(int availableIndex) {
        List<Vehicle> available = getAvailableVehicles();
        if (availableIndex < 0 || availableIndex >= available.size()) {
            return false;
        }
        Vehicle v = available.get(availableIndex);
        v.setAvailable(false);
        return true;
    }

    /** Return a vehicle by its full name (brand + name) */
    public boolean returnVehicle(String fullName) {
        for (Vehicle v : fleet) {
            if ((v.getBrand() + " " + v.getName()).equalsIgnoreCase(fullName)) {
                if (!v.isAvailable()) {
                    v.setAvailable(true);
                    return true;
                }
                break; // found but already available
            }
        }
        return false;
    }

    /** Helper to display a list */
    public static void displayList(List<Vehicle> list) {
        if (list.isEmpty()) {
            System.out.println("  (none)");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("  %d) %s%n", i + 1, list.get(i));
        }
    }
}

