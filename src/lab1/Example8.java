package lab1;
import java.util.Scanner;
public class Example8
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите день недели: ");
        String day = scanner.nextLine();
        System.out.print("Введите текущий месяц: ");
        String month = scanner.nextLine();
        System.out.print("Введите дату: ");
        int a = scanner.nextInt();
        System.out.println("Сегодня " + day + a + " " + month);
        scanner.close();
    }
}