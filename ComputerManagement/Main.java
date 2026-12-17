package ComputerManagement;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Computer> computers = new ArrayList<>();

        System.out.print("Enter the number of computers: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for computer " + (i + 1) + ":");
            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character
            System.out.print("Manufacturer: ");
            String manufacturer = scanner.nextLine();
            System.out.print("Year of Manufacture: ");
            int yearOfManufacture = scanner.nextInt();
            System.out.print("Price: ");
            double price = scanner.nextDouble();

            Computer computer = new Computer(id, manufacturer, yearOfManufacture, price);
            computers.add(computer);
        }

        System.out.println("\nList of Computers:");
        for (Computer computer : computers) {
            System.out.println("ID: " + computer.getId() +
                    ", Manufacturer: " + computer.getManufacturer() +
                    ", Year of Manufacture: " + computer.getYearOfManufacture() +
                    ", Price: $" + computer.getPrice());
        }

        scanner.close();
    }

}
