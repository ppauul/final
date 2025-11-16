package lab1;
import java.util.Scanner;
import java.time.Year;
public class Example12
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int year = Year.now().getValue();
        System.out.print("Введите ваш возраст: ");
        int age = scanner.nextInt();
        int b = year - age;
        System.out.println("Ваш год рождения: " + b);
        scanner.close();
    }
}
