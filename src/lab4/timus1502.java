package lab4;
import java.util.Scanner;
public class timus1502 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите максимальное число точек на одном конце костяшки домино: ");
        int a = scanner.nextInt();
        long d = 0;
        for (int i = 0; i <= a; i++)
        {
            for (int j = i; j <= a; j++)
            {
                d += (i + j);
            }
        }
        System.out.println("Всего для костяшек потребуется бриллиантов: " + d);
        scanner.close();
    }
}


