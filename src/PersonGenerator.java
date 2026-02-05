import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonGenerator {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<String> people = new ArrayList<>();

        System.out.println("Person Generator");

        boolean more = true;

        while (more) {

            System.out.print("Enter ID: ");
            String id = in.nextLine();

            System.out.print("Enter first name: ");
            String first = in.nextLine();

            System.out.print("Enter last name: ");
            String last = in.nextLine();

            System.out.print("Enter title: ");
            String title = in.nextLine();

            System.out.print("Enter year of birth: ");
            int yob = Integer.parseInt(in.nextLine());

            String record = id + ", " + first + ", " + last + ", " + title + ", " + yob;
            people.add(record);

            System.out.print("Add another person (Y or N): ");
            String ans = in.nextLine().trim().toUpperCase();
            more = ans.equals("Y");
        }

        System.out.print("Enter file name to save: ");
        String fileName = in.nextLine();

        Path file = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (String p : people) {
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