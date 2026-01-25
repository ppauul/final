package lab6;

public class ex9 {
    static void r(char[] a)
    {
        for (int i = 0, j = a.length-1; i < j; i++, j--)
        {
            char t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
    }
    public static void main(String[] args)
    {
        char[] a = {'A', 'B', 'C', 'D'};
        r(a);
        for (char c : a)
        {
            System.out.print(c + " ");
        }
    }
}