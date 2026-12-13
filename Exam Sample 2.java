import java.util.*;
import java.io.*;

public class Main {

    static ArrayList<String> products = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static String fileName = "inventory.txt";

    public static void main(String[] args) {

        loadFile();

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("[1] Add Product");
            System.out.println("[2] View Products");
            System.out.println("[3] Summary");
            System.out.println("[4] Search Product");
            System.out.println("[5] Save Inventory");
            System.out.println("[6] Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewProducts();
                    break;

                case 3:
                    displaySummary();
                    break;

                case 4:
                    searchProduct();
                    break;

                case 5:
                    saveFile();
                    break;

                case 6:
                    saveFile();
                    System.out.println("Program exited.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ADD PRODUCT
    static void addProduct() {

        System.out.println("\n===== ADD PRODUCT =====");

        System.out.print("Product ID: ");
        String id = sc.nextLine();

        System.out.print("Product Name: ");
        String name = sc.nextLine();

        System.out.print("Product Price: ");
        double price = sc.nextDouble();

        System.out.print("Product Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        if (id.isEmpty() || name.isEmpty()
                || price < 0 || quantity <= 0) {

            System.out.println("Invalid input!");
            return;
        }

        // Check duplicate ID
        for (String product : products) {

            String[] data = product.split("\\|");

            if (data[0].equalsIgnoreCase(id)) {
                System.out.println("Product ID already exists!");
                return;
            }
        }

        // Calculate total value
        double totalValue = price * quantity;

        System.out.println("\n===== PRODUCT SUMMARY =====");
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: PHP " + price);
        System.out.println("Product Quantity: " + quantity);
        System.out.println("Total Value: PHP " + totalValue);

        String product = id + "|" + name + "|"
                + price + "|" + quantity;

        products.add(product);

        System.out.println("\nProduct added successfully!");
    }

    // VIEW PRODUCTS
    static void viewProducts() {

        System.out.println("\n===== INVENTORY RECORDS =====");

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (String product : products) {

            String[] data = product.split("\\|");

            double price = Double.parseDouble(data[2]);
            int quantity = Integer.parseInt(data[3]);

            double totalValue = price * quantity;

            System.out.println("\n-----------------------------");
            System.out.println("Product ID: " + data[0]);
            System.out.println("Product Name: " + data[1]);
            System.out.println("Product Price: PHP " + price);
            System.out.println("Product Quantity: " + quantity);
            System.out.println("Total Value: PHP " + totalValue);
        }
    }

    // INVENTORY SUMMARY
    static void displaySummary() {

        System.out.println("\n===== INVENTORY SUMMARY =====");

        int totalProducts = products.size();
        int totalQuantity = 0;

        double totalInventoryValue = 0;

        for (String product : products) {

            String[] data = product.split("\\|");

            double price = Double.parseDouble(data[2]);
            int quantity = Integer.parseInt(data[3]);

            totalQuantity += quantity;
            totalInventoryValue += price * quantity;
        }

        System.out.println("Total Product Types: " + totalProducts);
        System.out.println("Total Items in Stock: " + totalQuantity);
        System.out.println("Total Inventory Value: PHP " + totalInventoryValue);
    }

    // SEARCH PRODUCT
    static void searchProduct() {

        System.out.println("\n===== SEARCH PRODUCT =====");

        System.out.print("Enter Product ID: ");
        String search = sc.nextLine();

        boolean found = false;

        for (String product : products) {

            String[] data = product.split("\\|");

            if (data[0].equalsIgnoreCase(search)) {

                double price = Double.parseDouble(data[2]);
                int quantity = Integer.parseInt(data[3]);

                double totalValue = price * quantity;

                System.out.println("\nProduct Found!");
                System.out.println("Product ID: " + data[0]);
                System.out.println("Product Name: " + data[1]);
                System.out.println("Product Price: PHP " + price);
                System.out.println("Product Quantity: " + quantity);
                System.out.println("Total Value: PHP " + totalValue);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching product found.");
        }
    }

    // SAVE FILE USING BUFFERED WRITER
    static void saveFile() {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(fileName))) {

            for (String product : products) {

                writer.write(product);
                writer.newLine();
            }

            System.out.println("Inventory saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving inventory: " + e.getMessage());
        }
    }

    // LOAD FILE USING BUFFERED READER
    static void loadFile() {

        try (BufferedReader reader =
                new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                products.add(line);
            }

            System.out.println("Inventory loaded successfully!");

        } catch (FileNotFoundException e) {

            System.out.println("No existing inventory found. Starting fresh.");

        } catch (IOException e) {

            System.out.println("Error loading inventory: " + e.getMessage());
        }
    }
}