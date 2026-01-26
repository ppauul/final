package lab8;
import java.io.*;
public class pr7 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = null;
        BufferedWriter bw = null;

        try {
            br = new BufferedReader(new FileReader("E:\\MyFile1.txt"), 1024);
            bw = new BufferedWriter(new FileWriter("E:\\MyFile2.txt"));

            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Ошибка!!!!");
        } finally {
            if (br != null) br.close();
            if (bw != null) {
                bw.flush();
                bw.close();
            }
        }
    }
}