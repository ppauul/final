package lab7;
import java.util.Scanner;
public class timus1885 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt();
        int t = sc.nextInt();
        int v = sc.nextInt();
        int x = sc.nextInt();
        sc.close();
        double h_min_fast = Math.max(0, h - x * t);
        double min_time;
        if (h_min_fast > 0)
        {
            min_time = h_min_fast / (v - x);
        }
        else
        {
            min_time = 0.0;
        }
        double max_time;
        if (h > x * t) {
            max_time = t;
        }
        else
        {
            max_time = (double) h / x;
        }
        System.out.println(min_time + " " + max_time);
    }
}
