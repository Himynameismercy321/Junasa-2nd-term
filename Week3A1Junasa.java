import java.io.FileWriter;
import java.io.IOException;

public class Week3A1Junasa {
    public static void main(String[] args) {
     try (FileWriter writer = new FileWriter("junasa.txt")) {

            writer.write("Daniel Junasa");

            System.out.println("Your name has been successfully saved to junasa.txt!");

        } catch (IOException e) {
            System.out.println("An error occurred while writing the file.");
            e.printStackTrace();
        }
    }
}
    