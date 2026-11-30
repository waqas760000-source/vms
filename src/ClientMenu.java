public class ClientMenu {
    private final RentalManagement manager;
    private final java.util.Scanner scanner;

    public ClientMenu(RentalManagement manager, java.util.Scanner scanner) {
        this.manager = manager;
        this.scanner = scanner;
    }

    public void show() {
        while (true) {
            System.out.println("\n--- Client Menu ---");
            System.out.println("1) Search Vehicles");
            System.out.println("2) Back to Role Selection");
            System.out.print("Choice: ");
            String opt = scanner.nextLine().trim();

            switch (opt) {
                case "1": searchPrompt(); break;
                case "2": return; // back to main role menu
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void searchPrompt() {
        System.out.print("Enter name or brand to search: ");
        String query = scanner.nextLine().trim();
        java.util.List<Vehicle> results = manager.search(query);
        System.out.println("\nSearch results:");
        RentalManagement.displayList(results);
    }
}

