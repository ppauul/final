package lab3;
import java.util.Random;
public class ex10 {
    public static void main(String[] args) {
        int[] array = new int[15];
        Random random = new Random();
        for (int i = 0; i < array.length; i++)
        {
            array[i] = random.nextInt(50) + 1;
        }
        System.out.println("Исходный массив:");
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] < array[j + 1])
                {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        System.out.println("\nОтсортированный массив в порядке убывания:");
        for (int value : array)
        {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
