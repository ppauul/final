package lab3;
import java.util.Scanner;
public class ex6 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int s = scanner.nextInt();
        if (s <= 0) {
            System.out.println("Ошибка: размер должен быть больше 0!");
            scanner.close();
            return;
        }
        int[] array = new int[s];
        for (int i = 0; i < s; i++) {
            array[i] = 2 + i * 5;
        }
        System.out.println("\nМассив:");
        for (int num : array) {
            System.out.print(num + " ");
        }
        scanner.close();
    }
}
