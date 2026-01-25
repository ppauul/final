package lab6;
import java.util.Scanner;
public class ex5 {
    static long sum(int n)
    {
        long s = 0;
        for (int i = 1; i <= n; i++)
        {
            s += i * i;
        }
        return s;
    }
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = scanner.nextInt();
        long result = sum(n);

        System.out.println("Сумма квадратов чисел до " + n + ": " + result);
        scanner.close();
    }
}