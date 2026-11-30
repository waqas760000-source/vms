import java.util.Scanner;

public class Main {
    private static final RentalManagement manager = new RentalManagement();
    private static final Scanner scanner = new Scanner(System.in);
    private static final AgentMenu agentMenu = new AgentMenu(manager, scanner);
    private static final ClientMenu clientMenu = new ClientMenu(manager, scanner);

    public static void main(String[] args) {
        seedSampleData();
        System.out.println("=== Vehicle Rental Management System ===");
        while (true) {
            System.out.println("\nSelect role:");
            System.out.println("1) Agent");
            System.out.println("2) Client");
            System.out.println("3) Exit");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    agentMenu.show();
                    break;
                case "2":
                    clientMenu.show();
                    break;
                case "3":
                    System.out.println("Good‑bye!");
                    return;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }

    private static void seedSampleData() {
        manager.addVehicle(new Vehicle("Camry", "Toyota", 2020, true, 45.0));
        manager.addVehicle(new Vehicle("Taurus", "Ford", 2019, false, 40.0));
        manager.addVehicle(new Vehicle("Accord", "Honda", 2021, true, 50.0));
    }
}
