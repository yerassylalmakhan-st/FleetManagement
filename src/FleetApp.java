import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {

    ArrayList<Vehicle> vehicles = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void run() {

        while (true) {
            System.out.println("\n1. Show vehicles");
            System.out.println("2. Add car");
            System.out.println("3. Add bus");
            System.out.println("4. Total insurance");
            System.out.println("5. Service all");
            System.out.println("6. Exit");

            int choice = scanner.nextInt();

            if (choice == 1) {
                for (Vehicle v : vehicles) {
                    System.out.println(v);
                }
            }

            if (choice == 2) {
                System.out.print("Model: ");
                String model = scanner.next();
                System.out.print("Year: ");
                int year = scanner.nextInt();
                System.out.print("Price: ");
                double price = scanner.nextDouble();
                System.out.print("Doors: ");
                int doors = scanner.nextInt();

                vehicles.add(new Car(model, year, price, doors));
            }

            if (choice == 3) {
                System.out.print("Model: ");
                String model = scanner.next();
                System.out.print("Year: ");
                int year = scanner.nextInt();
                System.out.print("Price: ");
                double price = scanner.nextDouble();
                System.out.print("Capacity: ");
                int capacity = scanner.nextInt();

                vehicles.add(new Bus(model, year, price, capacity));
            }

            if (choice == 4) {
                double sum = 0;
                for (Vehicle v : vehicles) {
                    sum += v.calculateInsuranceFee();
                }
                System.out.println("Total insurance: " + sum);
            }

            if (choice == 5) {
                for (Vehicle v : vehicles) {
                    if (v instanceof Servicable) {
                        ((Servicable) v).performService();
                    }
                }
            }

            if (choice == 6) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}
