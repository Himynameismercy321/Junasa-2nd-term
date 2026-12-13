import java.util.*;
import java.io.*;

public class Main {

    static ArrayList<String> records = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static String fileName = "computerlogs.txt";

    public static void main(String[] args) {

        loadFile();

        int choice;

        do {
            System.out.println("\n===== INTERNET CAFE MONITORING SYSTEM =====");
            System.out.println("[1] Add Computer Record");
            System.out.println("[2] View Records");
            System.out.println("[3] Summary");
            System.out.println("[4] Search Record");
            System.out.println("[5] Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addRecord();
                    break;

                case 2:
                    viewRecords();
                    break;

                case 3:
                    displaySummary();
                    break;

                case 4:
                    searchRecord();
                    break;

                case 5:
                    saveFile();
                    System.out.println("Records saved successfully.");
                    System.out.println("Program exited.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // ADD COMPUTER RECORD
    static void addRecord() {

        System.out.println("\n===== ADD COMPUTER RECORD =====");

        System.out.print("Computer Number: ");
        String computer = sc.nextLine();

        System.out.print("Customer Name: ");
        String customer = sc.nextLine();

        System.out.print("Hours Used: ");
        double hours = sc.nextDouble();

        System.out.print("Rate Per Hour: ");
        double rate = sc.nextDouble();
        sc.nextLine();

        if (computer.isEmpty() || customer.isEmpty()
                || hours <= 0 || rate < 0) {

            System.out.println("Invalid input!");
            return;
        }

        // Calculate total payment
        double totalPayment = hours * rate;

        // Display session calculation
        System.out.println("\n===== SESSION SUMMARY =====");
        System.out.println("Computer Number: " + computer);
        System.out.println("Customer Name: " + customer);
        System.out.println("Total Hours Used: " + hours);
        System.out.println("Rate Per Hour: PHP " + rate);
        System.out.println("Total Payment: PHP " + totalPayment);

        // Store record in ArrayList
        String record = computer + "|" + customer + "|"
                + hours + "|" + rate;

        records.add(record);

        System.out.println("\nComputer record added successfully!");
    }

    // VIEW ALL RECORDS
    static void viewRecords() {

        System.out.println("\n===== COMPUTER USAGE RECORDS =====");

        if (records.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        for (String record : records) {

            String[] data = record.split("\\|");

            double hours = Double.parseDouble(data[2]);
            double rate = Double.parseDouble(data[3]);

            double payment = hours * rate;

            System.out.println("\n-----------------------------");
            System.out.println("Computer Number: " + data[0]);
            System.out.println("Customer Name: " + data[1]);
            System.out.println("Hours Used: " + hours);
            System.out.println("Rate Per Hour: PHP " + rate);
            System.out.println("Total Payment: PHP " + payment);
        }
    }

    // DISPLAY SUMMARY
    static void displaySummary() {

        System.out.println("\n===== USAGE SUMMARY =====");

        int totalRecords = records.size();

        double totalHours = 0;
        double totalEarnings = 0;

        for (String record : records) {

            String[] data = record.split("\\|");

            double hours = Double.parseDouble(data[2]);
            double rate = Double.parseDouble(data[3]);

            totalHours += hours;
            totalEarnings += hours * rate;
        }

        System.out.println("Total Records: " + totalRecords);
        System.out.println("Total Hours Used: " + totalHours);
        System.out.println("Total Earnings: PHP " + totalEarnings);
    }

    // SEARCH COMPUTER RECORD
    static void searchRecord() {

        System.out.println("\n===== SEARCH COMPUTER RECORD =====");

        System.out.print("Enter Computer Number: ");
        String search = sc.nextLine();

        boolean found = false;

        for (String record : records) {

            String[] data = record.split("\\|");

            if (data[0].equalsIgnoreCase(search)) {

                double hours = Double.parseDouble(data[2]);
                double rate = Double.parseDouble(data[3]);

                double payment = hours * rate;

                System.out.println("\nRecord Found!");
                System.out.println("Computer Number: " + data[0]);
                System.out.println("Customer Name: " + data[1]);
                System.out.println("Hours Used: " + hours);
                System.out.println("Rate Per Hour: PHP " + rate);
                System.out.println("Total Payment: PHP " + payment);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching record found.");
        }
    }

    // SAVE FILE USING BUFFERED WRITER
    static void saveFile() {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(fileName))) {

            for (String record : records) {

                writer.write(record);
                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    // LOAD FILE USING BUFFERED READER
    static void loadFile() {

        try (BufferedReader reader =
                new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                records.add(line);
            }

        } catch (FileNotFoundException e) {

            System.out.println("No existing records found. Starting fresh.");

        } catch (IOException e) {

            System.out.println("Error loading records: " + e.getMessage());
        }
    }
}