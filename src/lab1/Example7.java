package lab1;
import java.util.Scanner;
public class Example7
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите ваше имя: ");
        String name = scanner.nextLine();
        System.out.print("Введите ваш возраст: ");
        int age = scanner.nextInt();
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age);
        scanner.close();
    }
}