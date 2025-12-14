package lab4;
import java.util.Random;
public class ex5 {
    public static void main(String[] args)
    {
        int a = 3;
        int b = 5;
        Random random = new Random();
        int[][] orig = new int[a][b];
        System.out.println("Исходный массив:");
        for (int i = 0; i < a; i++)
        {
            for (int j = 0; j < b; j++)
            {
                orig[i][j] = random.nextInt(50) + 1;
                System.out.printf("%3d ", orig[i][j]);
            }
            System.out.println();
        }
        int[][] itog = new int[b][a];
        for (int i = 0; i < a; i++)
        {
            for (int j = 0; j < b; j++)
            {
                itog[j][i] = orig[i][j];
            }
        }
        System.out.println("\nИтоговый массив:");
        for (int i = 0; i < b; i++)
        {
            for (int j = 0; j < a; j++)
            {
                System.out.printf("%3d ", itog[i][j]);
            }
            System.out.println();
        }
    }
}
