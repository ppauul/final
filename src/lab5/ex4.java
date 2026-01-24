package lab5;

import java.util.Scanner;
public class ex4 {
    char x;
    int y;

    ex4(int a, char b)
    {
        y = a; x = b;
    }
    ex4(double d)
    {
        x = (char)(int)d; y = (int)((d-(int)d)*100);
    }

    void out() { System.out.println("символ - " + x + " число - " + y); }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int num = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите символ: ");
        char sym = scanner.nextLine().charAt(0);
        ex4 m1 = new ex4(num, sym);
        m1.out();
        System.out.print("Введите дробь (например 65.1267): ");
        String input = scanner.nextLine();
        input = input.replace(',', '.');
        double d = Double.parseDouble(input);
        ex4 m2 = new ex4(d);
        m2.out();

        scanner.close();
    }
}