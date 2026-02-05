import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ProductReader {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        System.out.println("Choose a Product data file.");

        int result = chooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected.");
            return;
        }

        Path file = chooser.getSelectedFile().toPath();

        System.out.println("ID      Name            Description                 Cost");
        System.out.println("==============================================================");

        try (BufferedReader reader = Files.newBufferedReader(file)) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String id = parts[0].trim();
                String name = parts[1].trim();
                String desc = parts[2].trim();
                String cost = parts[3].trim();

                System.out.printf("%-7s %-15s %-25s %s%n",
                        id, name, desc, cost);
            }

        } catch (IOException e) {
            System.out.println("Could not read file.");
        }
    }
}