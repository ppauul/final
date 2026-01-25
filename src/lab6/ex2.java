package lab6;

public class ex2
{
    private static int z = 0;
    public static void view()
    {
        System.out.println("Текущее значение: " + z);
        z++;
    }

    public static void main(String[] args)
    {
        for (int i = 0; i < 10; i++)
        {
            view();
        }
    }
}
