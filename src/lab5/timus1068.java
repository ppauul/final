package lab5;
import java.util.Scanner;
public class timus1068 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int a = Math.min(1, n);
        int b = Math.max(1, n);
        int x = b - a + 1;

        int sum = (a + b) * x / 2;

        System.out.println(sum);
        scanner.close();
    }
}