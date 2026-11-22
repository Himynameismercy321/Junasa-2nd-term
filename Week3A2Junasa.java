import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Week3A2Junasa {
    public static void main(String[] args) {
        
      try (FileReader reader = new FileReader("junasanotes.txt");
             FileWriter writer = new FileWriter("junasabackup.txt")) {

            int character;

            while ((character = reader.read()) != -1) {
                writer.write(character);
            }

            System.out.println("File copied successfully!");

        } catch (IOException e) {
            System.out.println("An error occurred while copying the file.");
            e.printStackTrace();
        }
    }
}