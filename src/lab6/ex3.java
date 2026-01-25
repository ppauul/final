package lab6;

public class ex3 {

    static int max(int... n)
    {
        int m = n[0];
        for (int x : n) if (x > m) m = x;
        return m;
    }
    static int min(int... n)
    {
        int m = n[0];
        for (int x : n) if (x < m) m = x;
        return m;
    }
    static double avg(int... n)
    {
        int s = 0;
        for (int x : n) s += x;
        return (double) s / n.length;
    }
    public static void main(String[] args)
    {
        System.out.println("макс(3,7,1): " + max(3,7,1));
        System.out.println("мин(3,7,1): " + min(3,7,1));
        System.out.println("среднее(3,7,1): " + avg(3,7,1));

        int[] a = {5,10,15};
        System.out.println("\nДля массива {5,10,15}:");
        System.out.println("макс: " + max(a));
        System.out.println("мин: " + min(a));
        System.out.println("среднее: " + avg(a));
    }
}
