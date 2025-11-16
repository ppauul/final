package lab1;
import java.util.Scanner;
public class Example9
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите месяц: ");
        String m = scanner.nextLine();
        System.out.print("Введите, сколько дней в этом месяце: ");
        int d = scanner.nextInt();
        System.out.println(m + " содержит " + d + " дней.");
        scanner.close();
    }
}