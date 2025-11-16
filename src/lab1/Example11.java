package lab1;
import java.util.Scanner;
import java.time.Year;
public class Example11
{
    public static void main(String[] args)
    {
        int year = Year.now().getValue();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите Ваше имя: ");
        String name = scanner.nextLine();
        System.out.print("Введите Ваш год рождения: ");
        int b = scanner.nextInt();
        int age = year - b;
        System.out.println("Ваше имя: " + name);
        System.out.println("Ваш возраст: " + age);
        scanner.close();
    }
}
