package lab5;
import java.util.Scanner;

public class ex2 {
    char x, y;

    void print()
    {
        if (x <= y)
        {
            for (char i = x; i <= y; i++)
                System.out.print(i + " ");
        } else
        {
            for (char i = y; i <= x; i++)
                System.out.print(i + " ");
        }
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        ex2 printer = new ex2();
        String input1 = scanner.next();
        printer.x = input1.charAt(0);
        String input2 = scanner.next();
        printer.y = input2.charAt(0);
        printer.print();

        scanner.close();
    }
}