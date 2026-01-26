package timus;
import java.util.Scanner;

public class t2012 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        scanner.close();
        int totalTimeLeft = 4 * 60;
        int timeNeeded = (12 - a) * 45;

        if (timeNeeded <= totalTimeLeft)
        {
            System.out.println("YES");
        } else
        {
            System.out.println("NO");
        }
    }
}
