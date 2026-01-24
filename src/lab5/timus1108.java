package lab5;
import java.util.Scanner;
import java.math.BigInteger;
public class timus1108 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        BigInteger x = BigInteger.valueOf(1);
        for (int i = 0; i < n; i++) {
            BigInteger y = x.add(BigInteger.ONE);
            System.out.println(y);
            x = x.multiply(y);
        }
        scanner.close();
    }
}