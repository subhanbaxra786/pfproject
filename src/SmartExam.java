import java.util.Scanner;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SmartExam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] questions = {
                "Java is a ____ language?",
                "Which keyword is used to create an object?",
                "Which data type stores true/false?",
                "Which symbol is used for comments?"
        };

        String[][] options = {
                {"1. Low Level", "2. High Level", "3. Machine", "4. Assembly"},
                {"1. new", "2. create", "3. object", "4. class"},
                {"1. int", "2. float", "3. boolean", "4. double"},
                {"1. //", "2. ##", "3. **", "4. %%"}
        };

        int[] answers = {2, 1, 3, 1};

        System.out.println("U ready for Quiz? Start it now.");

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        int score = 0;

        for(int i = 0; i < questions.length; i++){

            System.out.println("\nQuestion " + (i+1) + ": " + questions[i]);

            for(int j = 0; j < 4; j++){
                System.out.println(options[i][j]);
            }

            int choice = 0;

            while(true){
                try{
                    System.out.print("Select option (1-4): ");
                    choice = input.nextInt();

                    if(choice >= 1 && choice <= 4){
                        break;
                    }
                    else{
                        System.out.println("Invalid choice! ");
                    }
                }
                catch(Exception e){
                    System.out.println("Please enter numbers only!");
                    input.next();
                }
            }

            if(choice == answers[i]){
                score++;
            }
        }

        double percentage = (score * 100.0) / questions.length;
        char grade;

        if(percentage >= 85) grade = 'A';
        else if(percentage >= 75) grade = 'B';
        else if(percentage >= 65) grade = 'C';
        else if(percentage >= 50) grade = 'D';
        else grade = 'F';

        System.out.println("\n Nama-e-Amaal");
        System.out.println("Name: " + name);
        System.out.println("Score: " + score + "/" + questions.length);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);

        try{
            FileWriter fw = new FileWriter("results.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());

            bw.write(name + "," + score + "," + grade + "," + date);
            bw.newLine();
            bw.close();
        }
        catch(IOException e){
            System.out.println("Error saving result!");
        }

        System.out.print("\nDo you want to see previous results? (yes/no): ");
        input.nextLine();
        String check = input.nextLine();

        if(check.equalsIgnoreCase("yes")){
            try{
                File file = new File("results.txt");

                if(!file.exists()){
                    System.out.println("No previous record found.");
                }
                else{
                    Scanner fileInput = new Scanner(file);

                    System.out.println("\n Previous Results");

                    while(fileInput.hasNextLine()){
                        System.out.println(fileInput.nextLine());
                    }

                    fileInput.close();
                }
            }
            catch(Exception e){
                System.out.println("Error reading results.");
            }
        }
        System.out.println("Its Done");
    }
}

