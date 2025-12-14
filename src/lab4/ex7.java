package lab4;
import java.util.Scanner;
public class ex7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество строк: ");
        int a = scanner.nextInt();
        System.out.print("Введите количество столбцов: ");
        int b = scanner.nextInt();
        int[][] array = new int[a][b];
        int z = 1;
        for (int i = 0; i < a; i++)
        {
            if (i % 2 == 0)
            {
                for (int j = 0; j < b; j++)
                {
                    array[i][j] = z++;
                }
            }
            else
            {
                for (int j = b - 1; j >= 0; j--)
                {
                    array[i][j] = z++;
                }
            }
        }
        for (int i = 0; i < a; i++)
        {
            for (int j = 0; j < b; j++)
            {
                System.out.printf("%4d", array[i][j]);
            }
            System.out.println();
        }
        scanner.close();
    }

}
