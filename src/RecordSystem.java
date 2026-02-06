import java.io.*;
import java.util.*;

public class  RecordSystem {

    static final String FILE_NAME = "StudentRecord.csv";

    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 Insert Student Record");
            System.out.println("2 Update Student Record");
            System.out.println("3 Delete Student Record");
            System.out.println("4 Display All Records");
            System.out.println("5 Exit");
            System.out.print("Enter choice: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) insertMenu(input);
            else if (choice == 2) updateRecord(input);
            else if (choice == 3) deleteRecord(input);
            else if (choice == 4) displayRecords();
            else if (choice == 5) break;
        }
    }
    static int countRecords() throws Exception {
        File file = new File(FILE_NAME);
        if (!file.exists()) return 0;

        Scanner sc = new Scanner(file);
        int count = 0;
        while (sc.hasNextLine()) {
            sc.nextLine();
            count++;
        }
        return count;
    }
    static void insertMenu(Scanner input) throws Exception {

        System.out.println("\n1 Insert at Start");
        System.out.println("2 Insert at End");
        System.out.println("3 Insert at Specific Position");
        System.out.print("Enter choice: ");
        int ch = input.nextInt();
        input.nextLine();

        System.out.print("Enter Name: ");
        String name = input.nextLine();
        System.out.print("Enter Age: ");
        String age = input.nextLine();
        System.out.print("Enter Contact: ");
        String contact = input.nextLine();

        String record = name + "," + age + "," + contact;

        if (ch == 1) insertAtPosition(record, 1);
        else if (ch == 2) insertAtEnd(record);
        else if (ch == 3) {
            System.out.print("Enter position: ");
            int pos = input.nextInt();
            insertAtPosition(record, pos);
        }
    }
    static void insertAtEnd(String record) throws Exception {
        FileWriter fw = new FileWriter(FILE_NAME, true);
        fw.write(record + "\n");
        fw.close();
    }

    static void insertAtPosition(String record, int pos) throws Exception {

        int n = countRecords();
        String[] data = new String[n + 1];

        if (n > 0) {
            Scanner sc = new Scanner(new File(FILE_NAME));
            for (int i = 0; i < n; i++)
                data[i] = sc.nextLine();
        }

        pos = Math.max(1, Math.min(pos, n + 1));

        for (int i = n; i >= pos; i--)
            data[i] = data[i - 1];

        data[pos - 1] = record;

        FileWriter fw = new FileWriter(FILE_NAME);
        for (int i = 0; i < data.length; i++)
            fw.write(data[i] + "\n");
        fw.close();
    }

    static void updateRecord(Scanner input) throws Exception {

        System.out.print("Enter old name: ");
        String oldName = input.nextLine();
        System.out.print("Enter new name: ");
        String newName = input.nextLine();

        int n = countRecords();
        if (n == 0) {
            System.out.println("File empty");
            return;
        }

        String[] data = new String[n];
        Scanner sc = new Scanner(new File(FILE_NAME));
        boolean found = false;

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            if (line.startsWith(oldName + ",")) {
                String[] parts = line.split(",");
                data[i] = newName + "," + parts[1] + "," + parts[2];
                found = true;
            } else {
                data[i] = line;
            }
        }

        if (!found) {
            System.out.println("Record not found");
            return;
        }

        FileWriter fw = new FileWriter(FILE_NAME);
        for (String s : data) fw.write(s + "\n");
        fw.close();
    }

    static void deleteRecord(Scanner input) throws Exception {

        System.out.print("Enter name to delete: ");
        String name = input.nextLine();

        int n = countRecords();
        if (n == 0) {
            System.out.println("File empty");
            return;
        }

        String[] data = new String[n];
        Scanner sc = new Scanner(new File(FILE_NAME));
        int k = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            if (line.startsWith(name + ",")) {
                found = true;
                continue;
            }
            data[k++] = line;
        }

        if (!found) {
            System.out.println("Record not found");
            return;
        }

        FileWriter fw = new FileWriter(FILE_NAME);
        for (int i = 0; i < k; i++)
            fw.write(data[i] + "\n");
        fw.close();
    }

    static void displayRecords() throws Exception {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No records found");
            return;
        }

        Scanner sc = new Scanner(file);
        System.out.println("\nStudent Records:");
        while (sc.hasNextLine())
            System.out.println(sc.nextLine());
    }
}
