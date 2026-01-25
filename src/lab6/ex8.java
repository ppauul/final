package lab6;

public class ex8 {
    public static double avg(int[] array)
    {
        if (array.length == 0)
        {
            return 0.0;
        }
        int sum = 0;
        int i = 0;
        while (i < array.length)
        {
            sum += array[i];
            i++;
        }
        return (double) sum / array.length;
    }
    public static void main(String[] args)
    {
        int[] arr = {10, 20, 30, 40};
        System.out.println(avg(arr));
    }
}
