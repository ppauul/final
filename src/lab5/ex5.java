package lab5;
import java.util.Scanner;
public class ex5 {
    private int num;
    // Конструкторы
    ex5()
    {
        set();
    }
    ex5(int x)
    {
        set(x);
    }
    // Методы
    void set() { num = 0; }
    void set(int x)
    {
        num = x > 100 ? 100 : x;
    }
    void check()
    {
        System.out.println("Число: " + num);
        System.out.println(num > 100 ? ">100" : num == 100 ? "=100" : "<100");
    }
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        ex5 n = new ex5();
        n.check();
        System.out.print("Введите число: ");
        n.set(scanner.nextInt());
        n.check();

        scanner.close();
    }
}