package lab4;

public class ex1 {
    public static void main(String[] args)
    {
        int w = 11;
        int h = 23;

        for (int i = 0; i < w; i++ )
        {
           System.out.print("_");

        }
        System.out.println();
        for (int j = 0; j < h - 2; j++)
        {
            System.out.print("|");
            for (int z = 0; z < w - 2; z++)
            {
               System.out.print(" ");
            }
            System.out.println("|");
        }
        if (h > 1)
        {
            for (int i = 0; i < w; i++ )
            {
                System.out.print("_");

            }
            System.out.println();
        }
    }
}
