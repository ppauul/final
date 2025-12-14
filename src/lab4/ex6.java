package lab4;
import java.util.Random;
public class ex6 {
    public static void main(String[] args)
    {
       int[][] array = {
               {1, 2, 3 ,4},
               {5, 6, 7, 8},
               {9, 10, 11, 12},
               {13, 14, 15, 16}
       };
       for (int i = 0; i < array.length; i++)
       {
          for (int j = 0; j < array[i].length; j++)
          {
              System.out.print(array[i][j] + "\t");
          }
          System.out.println();
       }
       Random random = new Random();
       int a = random.nextInt(array.length);
       int b = random.nextInt(array[0].length);
       System.out.print("Удаляем строку " + "(" + a + ") " + "и столбец " + "(" + b + ") " );
       System.out.println();
       int[][] newArray = new int[array.length - 1][array[0].length - 1];
       int c = 0;
       for (int i = 0; i < array.length; i++)
       {
           if (i == a) continue;
           int d = 0;
           for (int j = 0; j < array[i].length; j++)
           {
               if (j == b) continue;
               newArray[c][d] = array[i][j];
               d++;
           }
           c++;
       }
       for (int i = 0; i < newArray.length; i++)
       {
           for (int j = 0; j < newArray[i].length; j++)
           {
               System.out.print(newArray[i][j] + "\t");
           }
           System.out.println();
       }
    }
}
