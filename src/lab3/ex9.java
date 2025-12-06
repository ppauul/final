package lab3;
import java.util.Random;
public class ex9 {
    public static void main(String[] args) {
        int[] array = new int[15];
        Random random = new Random();
        for (int i = 0; i < array.length; i++)
        {
            array[i] = random.nextInt(20) + 1;
        }
        System.out.println("Массив:");
        for (int i = 0; i < array.length; i++)
        {
            System.out.print(array[i] + " ");
        }
        System.out.println();
        int min = array[0];
        for (int i = 1; i < array.length; i++)
        {
            if (array[i] < min)
            {
                min = array[i];
            }
        }
        System.out.println("\nМинимальное значение: " + min);
        System.out.print("Индексы минимальных элементов: ");
        for (int i = 0; i < array.length; i++)
        {
            if (array[i] == min)
            {
                    System.out.print(i + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
