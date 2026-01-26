package timus;
import java.util.*;
public class t1001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> list = new ArrayList<>();
        while (sc.hasNextDouble())
        {
            list.add(sc.nextDouble());
        }
        for (int i = list.size() - 1; i >= 0; i--)
        {
            System.out.printf("%.4f\n", Math.sqrt(list.get(i)));
        }
    }
}