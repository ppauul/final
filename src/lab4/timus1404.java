package lab4;
import java.util.Scanner;
public class timus1404 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String encr = scanner.nextLine();
        int[] n = new int[encr.length()];
        for (int i = 0; i < encr.length(); i++)
        {
            n[i] = encr.charAt(i) - 'a';
        }
        for (int i = n.length - 1; i > 0; i--)
        {
            n[i] = (n[i] - n[i - 1] + 26) % 26;
        }
        n[0] = (n[0] - 5 + 26) % 26;
        for (int i = 0; i < n.length; i++)
        {
            System.out.print((char)(n[i] + 'a'));
        }
        System.out.println();
        scanner.close();
    }
}
