package timus;
import java.util.*;
public class t1785 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        if (n < 5) System.out.println("few");
        else if (n < 10) System.out.println("several");
        else if (n < 20) System.out.println("pack");
        else if (n < 50) System.out.println("lots");
        else if (n < 100) System.out.println("horde");
        else if (n < 250) System.out.println("throng");
        else if (n < 500) System.out.println("swarm");
        else if (n < 1000) System.out.println("zounds");
        else System.out.println("legion");
    }
}