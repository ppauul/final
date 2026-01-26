package lab8;
import java.util.Scanner;
public class timus1209 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < N; i++) {
            long K = scanner.nextLong() - 1;
            long t = (long) Math.sqrt(8 * K + 1);
            if (t * t == (8 * K + 1)) {
                result.append("1 ");
            } else {
                result.append("0 ");
            }
        }
        System.out.println(result.toString().trim());
        scanner.close();
    }
}