package lab1;
import java.util.Scanner;
import java.time.Year;
public class Example10
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int year = Year.now().getValue();
        System.out.print("Введите год вашего рождения: ");
        int b = scanner.nextInt();
        int age = year - b;
        System.out.println("Вам " + age + " лет.");
        scanner.close();
    }
}