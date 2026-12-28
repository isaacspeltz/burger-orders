import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Reads the menu from menu.csv, located in the project root.
 * Each line has the format: name,price  (e.g. Fries,3.75)
 *
 * 1. nextLine() reads one line of the file.
 * 2. split(",") separates it: parts[0] = name, parts[1] = price.
 * 3. parseDouble converts the price from text to a number.
 * 4. A new Product is created and added to the menu list.
 */

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> menu = new ArrayList<>();

        try (Scanner reader = new Scanner(Paths.get("menu.csv"))) {
            while (reader.hasNextLine()) {
                String[] parts = reader.nextLine().split(",");
                menu.add(new Product(parts[0], Double.parseDouble(parts[1])));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        Order order = new Order();
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose an item (0 to finish):");
            for (int i = 0; i < menu.size(); i++) {
                System.out.println((i + 1) + ". " + menu.get(i));
            }

            int choice = Integer.parseInt(input.nextLine());

            if (choice == 0) {
                break;
            }

            if (choice < 1 || choice > menu.size()) {
                System.out.println("Invalid option.");
            } else {
                order.add(menu.get(choice - 1));
            }
        }

        System.out.println("\nYour order:");
        order.print();
        System.out.println("Total: US$ " + order.getTotal());
    }
}