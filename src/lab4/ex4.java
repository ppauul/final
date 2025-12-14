package lab4;

public class ex4 {
    public static void main(String[] args)
    {
        int a = 5;
        char[][] array = new char[a][a];
        for (int i = 0; i < a; i++) {
            for (int j = 0; j <= i; j++)
            {
                array[i][j] = '^';
                System.out.print(array[i][j]);
            }
            System.out.println();
        }

    }

}
