import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductWriter {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<String> products = new ArrayList<>();

        System.out.println("Product Writer");

        boolean more = true;

        while (more) {

            System.out.print("Enter ID: ");
            String id = in.nextLine();

            System.out.print("Enter product name: ");
            String name = in.nextLine();

            System.out.print("Enter description: ");
            String desc = in.nextLine();

            System.out.print("Enter cost: ");
            double cost = Double.parseDouble(in.nextLine());

            String record = id + ", " + name + ", " + desc + ", " + cost;
            products.add(record);

            System.out.print("Add another product (Y or N): ");
            String ans = in.nextLine().trim().toUpperCase();
            more = ans.equals("Y");
        }

        System.out.print("Enter file name to save: ");
        String fileName = in.nextLine();

        Path file = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (String p : products) {
                writer.write(p);
                writer.newLine();
            }
            System.out.println("File saved.");
        }
        catch (IOException e) {
            System.out.println("Could not write file.");
        }
    }
}