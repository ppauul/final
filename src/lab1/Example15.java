package lab1;
import java.util.Scanner;
public class Example15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Первое число: ");
        float a = scanner.nextFloat();
        System.out.print("Второе число: ");
        float b = scanner.nextFloat();
        float sum = a + b;
        System.out.println("Сумма чисел: " + sum);
        if (a >= b)
        {
            float dif = a - b;
            System.out.println("Разность чисел: " + dif);
        }
        else
        {
            double dif = b - a;
            System.out.println("Разность чисел: " + dif);
        }
        scanner.close();
    }
}