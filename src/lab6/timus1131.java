package lab6;
import java.util.Scanner;
public class timus1131 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        long N = scanner.nextLong();
        long K = scanner.nextLong();
        long time = 0;
        long comp = 1;
        while (comp < N)
        {
            long add = Math.min(comp, K);
            comp += add;
            time++;
        }

        System.out.println(time);
        scanner.close();
    }
}