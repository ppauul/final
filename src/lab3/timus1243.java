package lab3;
import java.util.Scanner;
import java.math.BigInteger;
public class timus1243 {
    public static void main(String[] args) {
        System.out.print("Введите количество вещей, которые хотят поделить гномы: ");
        Scanner scanner = new Scanner(System.in);
        String n = scanner.nextLine();
        BigInteger a = new BigInteger(n);
        BigInteger belo = a.mod(BigInteger.valueOf(7));
        System.out.println(belo);
        scanner.close();
    }
}
