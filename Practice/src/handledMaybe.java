import java.io.*;
public class handledMaybe {
    public static void main(String[] args) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("Done.txt",true));
        bw.write("ali 25\n");
        bw.write("ab 20\n");
        bw.close();

        int [] marks = new int[5];
        int sum = 0;
        int count = 0;

        BufferedReader br = new BufferedReader(new FileReader("Done.txt"));
        String line;
        while ((line= br.readLine()) != null) {
            String[] data = line.split(" ");
            marks[count] = Integer.parseInt(data[1]);
            sum += marks[count];
            count++;
        }
        br.close();
        double avg = (double) sum/count;
        System.out.println("Average marks:"+avg);
    }
}
