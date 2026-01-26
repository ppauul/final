package timus;
import java.util.Scanner;
public class t2066 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt(); // Наименьшее число
        int b = scanner.nextInt(); // Среднее число
        int c = scanner.nextInt(); // Наибольшее число
        scanner.close();
        int result1 = a + b - c;
        int result2 = a - b * c;
        int result3 = a * b - c;
        int result4 = a - b - c;
        int result5 = a + b * c;
        int minResult = Math.min(result1, Math.min(result2, Math.min(result3, Math.min(result4, result5))));
        System.out.println(minResult);
    }
}
