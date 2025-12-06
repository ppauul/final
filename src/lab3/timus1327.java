package lab3;
import java.util.Scanner;
public class timus1327 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int t1 = (b + 1) / 2;
        int t2 = a / 2;
        int result = t1 - t2;
        System.out.println(result);
        scanner.close();
    }
}

