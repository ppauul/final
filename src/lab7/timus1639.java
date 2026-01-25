package lab7;
import java.util.Scanner;
public class timus1639 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();

        if ((m * n) % 2 == 0)
        {
            System.out.println("[second]=:]");
        }
        else
        {
            System.out.println("[:=[first]");
        }
        sc.close();
    }
}
