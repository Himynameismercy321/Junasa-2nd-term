import java.util.*;
import java.io.*;

public class Main {

    static ArrayList<String> students = new ArrayList<>();
    static ArrayList<String> savedStudents = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);
    static String fileName = "students.txt";

    public static void main(String[] args) {

        loadFile();

        int choice;

        do {
            System.out.println("\n===== STUDENT RECORD SYSTEM =====");
            System.out.println("[1] Add");
            System.out.println("[2] View");
            System.out.println("[3] Summary");
            System.out.println("[4] Search");
            System.out.println("[5] Save");
            System.out.println("[6] Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    summary();
                    break;

                case 4:
                    searchStudent();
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

    // ADD METHOD
    public static void addStudent() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        students.add(name);

        System.out.println("Student added!");
        System.out.println("Remember to save your records.");
    }

    // VIEW METHOD
    public static void viewStudents() {

        if (savedStudents.isEmpty()) {
            System.out.println("No saved student records found.");
        } else {

            System.out.println("\n===== STUDENT LIST =====");

            for (int i = 0; i < savedStudents.size(); i++) {
                System.out.println((i + 1) + ". " + savedStudents.get(i));
            }
        }
    }

    // SUMMARY METHOD
    public static void summary() {

        System.out.println("\n===== SUMMARY =====");
        System.out.println("Total saved students: " + savedStudents.size());
    }

    // SEARCH METHOD
    public static void searchStudent() {

        System.out.print("Enter student name to search: ");
        String search = sc.nextLine();

        boolean found = false;

        for (String student : savedStudents) {

            if (student.equalsIgnoreCase(search)) {
                System.out.println("Student found: " + student);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // SAVE METHOD
    public static void saveFile() {

        try {
            FileWriter writer = new FileWriter(fileName);

            for (String student : students) {
                writer.write(student + "\n");
            }

            writer.close();

            savedStudents.clear();
            savedStudents.addAll(students);

            System.out.println("Records saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    // LOAD METHOD
    public static void loadFile() {

        try {
            File file = new File(fileName);

            if (file.exists()) {

                Scanner reader = new Scanner(file);

                while (reader.hasNextLine()) {
                    String name = reader.nextLine();

                    students.add(name);
                    savedStudents.add(name);
                }

                reader.close();
            }

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}