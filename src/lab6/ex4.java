package lab6;
import java.util.Scanner;
public class ex4 {

    static long fact(int n)
    {
        long r = 1;
        for (int i = n; i > 0; i -= 2)
        {
            r *= i;
        }
        return r;
    }
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int n = scanner.nextInt();
        System.out.println(n + "!! = " + fact(n));

        scanner.close();
    }
}
