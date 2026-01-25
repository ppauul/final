package lab6;
import java.util.Scanner;
public class timus1409 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int h = scanner.nextInt();
        int l = scanner.nextInt();
        int nh = l - 1;
        int nl = h - 1;
        System.out.println(nh + " " + nl);
        scanner.close();
    }
}