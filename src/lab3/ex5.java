package lab3;
import java.util.Scanner;
public class ex5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите числа: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Количество должно быть больше 0");
            scanner.close();
            return;
        }
        int a = 0;
        int b = 0;
        int c = 1;
        System.out.println("\nЧисла, удовлетворяющие условиям:");
        while (b < n) {
            if (c % 5 == 2 || c % 3 == 1) {
                System.out.print(c + " ");
                a += c;
                b++;
                if (b % 10 == 0) {
                    System.out.println();
                }
            }
            c++;
        }
        System.out.println("Сумма: " + a);
        System.out.println("Количество чисел: " + b);
        scanner.close();
    }
}
