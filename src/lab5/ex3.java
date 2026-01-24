package lab5;
import java.util.Scanner;
public class ex3 {
    int a, b;
    ex3()
    {
        a = b = 0;
        System.out.println("Создано: a=0, b=0");
    }
    ex3(int x)
    {
        a = b = x;
        System.out.println("Создано: a=" + x + ", b=" + x);
    }
    ex3(int x, int y)
    {
        a = x;
        b = y;
        System.out.println("Создано: a=" + x + ", b=" + y);
    }
    void view()
    {
        System.out.println("a=" + a + ", b=" + b);
    }
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Без аргументов:");
        ex3 t1 = new ex3();
        t1.view();

        System.out.print("\n2. С одним числом: ");
        ex3 t2 = new ex3(scanner.nextInt());
        t2.view();

        System.out.print("\n3. С двумя числами (через пробел): ");
        ex3 t3 = new ex3(scanner.nextInt(), scanner.nextInt());
        t3.view();

        scanner.close();
    }
}

