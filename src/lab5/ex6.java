package lab5;
public class ex6 {
    private int max, min;

    ex6()
    {
        max = min = 0;
    }
    ex6(int n)
    {
        max = min = n;
    }
    ex6(int a, int b)
    {
        set(a, b);
    }
    void set(int n)
    {
        if (n > max) max = n;
        if (n < min) min = n;
    }
    void set(int a, int b)
    {
        if (a > max || b > max)
        {
            max = (a > b) ? a : b;
        }
        if (a < min || b < min)
        {
            min = (a < b) ? a : b;
        }
    }
    void print()
    {
        System.out.println("Max: " + max + ", Min: " + min);
    }
}