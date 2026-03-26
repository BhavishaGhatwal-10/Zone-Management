import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ZoneManager manager = new ZoneManager();

        while (true) {
            System.out.println("\n=== Zone Management System ===");
            System.out.println("1. Add Zone");
            System.out.println("2. View Zones");
            System.out.println("3. Update Zone");
            System.out.println("4. Delete Zone");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Zone ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Zone Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    manager.addZone(new Zone(id, name, desc));
                    break;

                case 2:
                    manager.viewZones();
                    break;

                case 3:
                    System.out.print("Enter Zone ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new description: ");
                    String newDesc = sc.nextLine();

                    manager.updateZone(updateId, newName, newDesc);
                    break;

                case 4:
                    System.out.print("Enter Zone ID to delete: ");
                    int deleteId = sc.nextInt();
                    manager.deleteZone(deleteId);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}