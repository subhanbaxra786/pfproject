import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class run {
    public static void main(String[] args) {

        try {
            // Step 1: Create file reference
            File file = new File("students.txt");

            // Step 2: Create the actual file
            file.createNewFile();

            // Step 3: Write data into the file
            FileWriter writer = new FileWriter(file);

            writer.write("Student 1:\n");
            writer.write("Name: Ali\n");
            writer.write("Age: 20\n\n");

            writer.write("Student 2:\n");
            writer.write("Name: Sara\n");
            writer.write("Age: 19\n");

            writer.close();

            System.out.println("Data written successfully!");

        } catch (IOException e) {
            System.out.println("An error occurred");
        }
    }
}

