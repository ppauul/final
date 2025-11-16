package lab1;
import java.util.Scanner;
public class Example14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int num = scanner.nextInt();
        int a = num - 1;
        int b = num + 1;
        int sum = a + b + num;
        int c = sum * sum;
        System.out.println(a);
        System.out.println(num);
        System.out.println(b);
        System.out.println(c);
        scanner.close();
    }
}
