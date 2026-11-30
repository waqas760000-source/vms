public class AgentMenu {
    private final RentalManagement manager;
    private final java.util.Scanner scanner;

    public AgentMenu(RentalManagement manager, java.util.Scanner scanner) {
        this.manager = manager;
        this.scanner = scanner;
    }

    public void show() {
        while (true) {
            System.out.println("\n--- Agent Menu ---");
            System.out.println("1) Add Vehicle");
            System.out.println("2) Display Available Vehicles");
            System.out.println("3) Search Vehicles");
            System.out.println("4) Rent Vehicle");
            System.out.println("5) Return Vehicle");
            System.out.println("6) Back to Role Selection");
            System.out.print("Choice: ");
            String opt = scanner.nextLine().trim();

            switch (opt) {
                case "1": addVehiclePrompt(); break;
                case "2": displayAvailable(); break;
                case "3": searchPrompt(); break;
                case "4": rentVehiclePrompt(); break;
                case "5": returnVehiclePrompt(); break;
                case "6": return; // exit to role selection
                default: System.out.println("Invalid option.");
            }
        }
    }

    // ----- helper methods -----
    private void addVehiclePrompt() {
        System.out.print("Model/Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Brand: ");
        String brand = scanner.nextLine().trim();
        System.out.print("Year (e.g., 2020): ");
        int year = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Insurance included? (y/n): ");
        boolean ins = scanner.nextLine().trim().equalsIgnoreCase("y");
        System.out.print("Daily rate (e.g., 45.0): ");
        double rate = Double.parseDouble(scanner.nextLine().trim());

        manager.addVehicle(new Vehicle(name, brand, year, ins, rate));
        System.out.println("Vehicle added successfully.");
    }

    private void displayAvailable() {
        System.out.println("\nAvailable Vehicles:");
        java.util.List<Vehicle> available = manager.getAvailableVehicles();
        RentalManagement.displayList(available);
    }

    private void searchPrompt() {
        System.out.print("Enter name or brand to search: ");
        String query = scanner.nextLine().trim();
        java.util.List<Vehicle> results = manager.search(query);
        System.out.println("\nSearch results:");
        RentalManagement.displayList(results);
    }

    private void rentVehiclePrompt() {
        java.util.List<Vehicle> available = manager.getAvailableVehicles();
        if (available.isEmpty()) {
            System.out.println("No vehicles available for rent.");
            return;
        }
        System.out.println("\nPick a vehicle to rent:");
        RentalManagement.displayList(available);
        System.out.print("Enter number: ");
        int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
        if (manager.rentVehicle(idx)) {
            System.out.println("Vehicle rented successfully.");
        } else {
            System.out.println("Invalid selection.");
        }
    }

    private void returnVehiclePrompt() {
        System.out.print("Enter full name of vehicle to return (Brand Model): ");
        String fullName = scanner.nextLine().trim();
        if (manager.returnVehicle(fullName)) {
            System.out.println("Vehicle returned successfully.");
        } else {
            System.out.println("Vehicle not found or already available.");
        }
    }
}

