package lab6;

public class ex6 {
    public static int[] one(int[] array, int n)
    {
        int size;
        if (n > array.length)
        {
            size = array.length;
        }
        else
        {
            size = n;
        }
        int[] result = new int[size];
        for (int i = 0; i < size; i++)
        {
            result[i] = array[i];
        }
        return result;
    }
    public static void out(String label, int[] array) {
        System.out.print(label + ": [");
        for (int i = 0; i < array.length; i++)
        {
            System.out.print(array[i]);
            if (i < array.length - 1)
            {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public static void main(String[] args)
    {
        int[] original = {10, 20, 30, 40, 50};
        out("Исходный массив", original);
        int[] result1 = one(original, 3);
        out("Первые 3 элемента", result1);
    }
}
