package lab6;
import java.util.Arrays;
public class ex7 {
    static int[] codes(char[] c)
    {
        int[] r = new int[c.length];
        for (int i = 0; i < c.length; i++)
        {
            r[i] = c[i];
        }
        return r;
    }
    public static void main(String[] args)
    {
        char[] text = {'H', 'e', 'l', 'l', 'o'};
        char[] num = {'1', '2', '3'};
        char[] symb = {'!', '?', '@'};
        System.out.println("'" + new String(text) + "' = " + Arrays.toString(codes(text)));
        System.out.println("'" + new String(num) + "' = " + Arrays.toString(codes(num)));
        System.out.println("'" + new String(symb) + "' = " + Arrays.toString(codes(symb)));
    }
}