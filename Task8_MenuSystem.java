import java.util.Scanner;

public class Task8_MenuSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Start Service");
            System.out.println("2. Stop Service");
            System.out.println("3. Restart Service");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> System.out.println("Service Started");
                case 2 -> System.out.println("Service Stopped");
                case 3 -> System.out.println("Service Restarted");
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
