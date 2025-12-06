package lab3;
import java.util.Scanner;
public class ex3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество цифр, которые будут в последовательности: ");
        int n = scanner.nextInt();
        if (n <= 0)
        {
            System.out.print("Чисел должно быть больше 0");
            scanner.close();
            return;
        }
        long a = 1, b = 1;
        for (int i = 1; i <= n; i ++)
        {
           System.out.print(a + " ");
           long c = a + b;
           a = b;
           b = c;
        }
        System.out.println();
        scanner.close();
    }
}
