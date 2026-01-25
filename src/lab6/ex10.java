package lab6;
import java.util.Scanner;
public class ex10 {
    public static int[] minmax(int... num)
    {
        if (num.length == 0) {
            return new int[]{0, 0};
        }
        int min = num[0];
        int max = num[0];
        for (int a : num) {
            if (a < min) {
                min = a;
            }
            if (a > max) {
                max = a;
            }
        }
        return new int[]{max, min};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите числа через пробел: ");
        String input = scanner.nextLine();
        String[] parts = input.split(" ");
        int[] num = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            num[i] = Integer.parseInt(parts[i]);
        }
        int[] result = minmax(num);
        System.out.println("Результат: [" + result[0] + ", " + result[1] + "]");
        scanner.close();
    }
}
