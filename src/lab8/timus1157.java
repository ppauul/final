package lab8;
import java.util.Scanner;
public class timus1157 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int M = scanner.nextInt();
        int N = scanner.nextInt();
        int K = scanner.nextInt();
        int[] ways = new int[10001];
        for (int i = 1; i <= 10000; i++)
        {
            ways[i] = countWays(i);
        }
        int answer = 0;
        for (int L = K + 1; L <= 10000; L++)
        {
            if (ways[L] == N && ways[L - K] == M)
            {
                answer = L;
                break;
            }
        }

        System.out.println(answer);
        scanner.close();
    }
    private static int countWays(int n)
    {
        int count = 0;
        int limit = (int) Math.sqrt(n);
        for (int i = 1; i <= limit; i++)
        {
            if (n % i == 0)
            {
                count++;
            }
        }
        return count;
    }
}
