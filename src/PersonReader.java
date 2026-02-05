import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PersonReader {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        System.out.println("Choose a Person data file.");

        int result = chooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected.");
            return;
        }

        Path file = chooser.getSelectedFile().toPath();

        System.out.println("ID      Firstname   Lastname    Title   YOB");
        System.out.println("===================================================");

        try (BufferedReader reader = Files.newBufferedReader(file)) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String id = parts[0].trim();
                String first = parts[1].trim();
                String last = parts[2].trim();
                String title = parts[3].trim();
                String yob = parts[4].trim();

                System.out.printf("%-7s %-11s %-11s %-7s %s%n",
                        id, first, last, title, yob);
            }

        } catch (IOException e) {
            System.out.println("Could not read file.");
        }
    }
}