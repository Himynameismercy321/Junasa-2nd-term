import java.util.*;
import java.io.*;

public class calc {

    static ArrayList<Enrollment> enrollments = new ArrayList<>();
    static ArrayList<Enrollment> savedEnrollments = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);
    static String fileName = "enrollment.txt";

    // ENROLLMENT CLASS
    static class Enrollment {

        String id, name, course, description;
        int units;
        double rate;

        Enrollment(String id, String name, String course,
                   String description, int units, double rate) {

            this.id = id;
            this.name = name;
            this.course = course;
            this.description = description;
            this.units = units;
            this.rate = rate;
        }

        // TUITION CALCULATION
        double calculateTuition() {
            return units * rate;
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        loadFile();

        int choice;

        do {
            System.out.println("\n===== SCHOOL ENROLLMENT SYSTEM =====");
            System.out.println("[1] Add Enrollment");
            System.out.println("[2] View Enrollments");
            System.out.println("[3] Summary");
            System.out.println("[4] Search Enrollment");
            System.out.println("[5] Save Records");
            System.out.println("[6] Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addEnrollment();
                    break;

                case 2:
                    viewEnrollments();
                    break;

                case 3:
                    summary();
                    break;

                case 4:
                    searchEnrollment();
                    break;

                case 5:
                    saveFile();
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    // ADD ENROLLMENT METHOD
    public static void addEnrollment() {

        System.out.println("\n===== ADD ENROLLMENT =====");

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        // CHECK DUPLICATE ID
        for (Enrollment e : savedEnrollments) {
            if (e.id.equalsIgnoreCase(id)) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        for (Enrollment e : enrollments) {
            if (e.id.equalsIgnoreCase(id)) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Course Description: ");
        String description = sc.nextLine();

        System.out.print("Enter Number of Units: ");
        int units = sc.nextInt();

        System.out.print("Enter Rate per Unit: ");
        double rate = sc.nextDouble();
        sc.nextLine();

        if (units <= 0 || rate <= 0) {
            System.out.println("Invalid units or rate!");
            return;
        }

        Enrollment student = new Enrollment(
            id, name, course, description, units, rate
        );

        enrollments.add(student);

        System.out.println("\nEnrollment added successfully!");

        System.out.println("Student: " + name);
        System.out.println("Course: " + course);
        System.out.println("Units: " + units);

        System.out.printf("Rate per Unit: P%.2f%n", rate);

        System.out.printf("Total Tuition: P%.2f%n",
                student.calculateTuition());

        System.out.println("Please save your records.");
    }

    // VIEW ENROLLMENTS METHOD
    public static void viewEnrollments() {

        if (savedEnrollments.isEmpty()) {
            System.out.println("\nNo saved enrollment records.");
            return;
        }

        System.out.println("\n===== ENROLLMENT RECORDS =====");

        for (Enrollment e : savedEnrollments) {

            System.out.println("\nStudent ID: " + e.id);
            System.out.println("Student Name: " + e.name);
            System.out.println("Course: " + e.course);
            System.out.println("Description: " + e.description);
            System.out.println("Units: " + e.units);

            System.out.printf("Rate per Unit: P%.2f%n", e.rate);

            System.out.printf("Tuition: P%.2f%n",
                    e.calculateTuition());
        }
    }

    // SUMMARY METHOD
    public static void summary() {

        if (savedEnrollments.isEmpty()) {
            System.out.println("\nNo saved records to summarize.");
            return;
        }

        int totalStudents = savedEnrollments.size();
        int totalUnits = 0;

        double totalTuition = 0;
        double highestTuition = 0;

        String highestStudent = "";

        for (Enrollment e : savedEnrollments) {

            double tuition = e.calculateTuition();

            totalUnits += e.units;
            totalTuition += tuition;

            if (tuition > highestTuition) {
                highestTuition = tuition;
                highestStudent = e.name;
            }
        }

        double averageTuition = totalTuition / totalStudents;

        System.out.println("\n===== ENROLLMENT SUMMARY =====");

        System.out.println("Total Enrolled Students: " + totalStudents);
        System.out.println("Total Units: " + totalUnits);

        System.out.printf("Total Tuition Collection: P%.2f%n",
                totalTuition);

        System.out.printf("Average Tuition: P%.2f%n",
                averageTuition);

        System.out.println("\n===== HIGHEST TUITION =====");

        System.out.println("Student: " + highestStudent);

        System.out.printf("Tuition: P%.2f%n",
                highestTuition);
    }

    // SEARCH ENROLLMENT METHOD
    public static void searchEnrollment() {

        System.out.print("\nEnter Student ID to search: ");
        String search = sc.nextLine();

        boolean found = false;

        for (Enrollment e : savedEnrollments) {

            if (e.id.equalsIgnoreCase(search)) {

                System.out.println("\n===== STUDENT FOUND =====");

                System.out.println("Student ID: " + e.id);
                System.out.println("Student Name: " + e.name);
                System.out.println("Course: " + e.course);
                System.out.println("Description: " + e.description);
                System.out.println("Units: " + e.units);

                System.out.printf("Rate per Unit: P%.2f%n", e.rate);

                System.out.printf("Tuition: P%.2f%n",
                        e.calculateTuition());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student record not found.");
        }
    }

    // SAVE FILE METHOD (BUFFERED WRITER)
    public static void saveFile() {

        try {

            BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName)
            );

            // WRITE PREVIOUSLY SAVED RECORDS
            for (Enrollment e : savedEnrollments) {

                writer.write(e.id + "|" + e.name + "|" +
                    e.course + "|" + e.description + "|" +
                    e.units + "|" + e.rate);

                writer.newLine();
            }

            // WRITE NEW RECORDS
            for (Enrollment e : enrollments) {

                writer.write(e.id + "|" + e.name + "|" +
                    e.course + "|" + e.description + "|" +
                    e.units + "|" + e.rate);

                writer.newLine();
            }

            writer.close();

            // TRANSFER NEW RECORDS TO SAVED LIST
            savedEnrollments.addAll(enrollments);
            enrollments.clear();

            System.out.println("\nRecords saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving records.");
        }
    }

    // LOAD FILE METHOD (BUFFERED READER)
    public static void loadFile() {

        try {

            File file = new File(fileName);

            if (file.exists()) {

                BufferedReader reader = new BufferedReader(
                    new FileReader(fileName)
                );

                String line;

                while ((line = reader.readLine()) != null) {

                    String[] data = line.split("\\|", -1);

                    if (data.length == 6) {

                        Enrollment e = new Enrollment(
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            Integer.parseInt(data[4]),
                            Double.parseDouble(data[5])
                        );

                        savedEnrollments.add(e);
                    }
                }

                reader.close();
            }

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error loading enrollment records.");
        }
    }
}