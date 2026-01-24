package lab5;

import java.util.Scanner;

public class ex1 {
    private char field;
    public void symbols(char a)
    {
        field = a;
    }
    public int symcode() {
        return field;
    }
    public void view() {
        System.out.printf("Символ: %c, код: %d%n", field, (int) field);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ex1 obj = new ex1();
        System.out.println("Введите символ:");
        char s = scanner.nextLine().charAt(0);
        obj.symbols(s);
        obj.view();
        scanner.close();
    }
}
