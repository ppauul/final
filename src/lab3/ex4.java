package lab3;
import java.util.Scanner;
public class ex4 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите два числа");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int min = Math.min(a, b);
        int max = Math.max(a, b);
        int c = min;
        while (c <= max)
        {
         System.out.print(c + " ");
          c ++;
        }
        System.out.println();
        scanner.close();
    }

}
