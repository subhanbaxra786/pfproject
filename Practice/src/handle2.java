import java.io.*;
public class handle2 {
    public static void main(String[] args) throws Exception {
        writerResults();
        readerResults();
    }
    static void writerResults() throws Exception{
        BufferedWriter bw = new BufferedWriter(new FileWriter("Done2.txt"));
        bw.write("Ali 45\n");
        bw.write("Dam 43\n");
        bw.write("Moon 55\n");
        bw.close();
    }
    static void readerResults() throws Exception{
        int[] marks = new int[5];
        int sum=0;
        int count=0;

        BufferedReader br = new BufferedReader(new FileReader("Done2.txt"));
        BufferedWriter f = new BufferedWriter(new FileWriter("result.txt"));
        String line;
        while ((line= br.readLine())!=null){
            String[] data = line.split(" ");
            String name = data[0];
            int mark =Integer.parseInt(data[1]);
            sum+=mark;
            count++;
            f.write(name+" "+mark+"\n");
        }
        double avg = (double) sum/count;
        int total = sum;
        f.write(String.format("Average %.2f\n", avg));
        f.write("Total "+total+"\n");
        br.close();
        f.close();

    }
}
