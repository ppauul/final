package lab7;
class One1
{
    private String text;
    One1(String t)
    {
        text = t;
    }
    void show()
    {
        System.out.println("Первый: " + text);
    }
}
class Two2 extends One1
{
    protected int num;

    Two2(String t, int n)
    {
        super(t);
        num = n;
    }

    void show()
    {
        System.out.println("Второй: " + num);
    }
}

class Three3 extends One1
{
    protected char ch;

    Three3(String t, char c)
    {
        super(t);
        ch = c;
    }

    void show()
    {
        System.out.println("Третий: " + ch);
    }
}
public class ex5
{
    public static void main(String[] args)
    {
        One1 b = new One1("abc");
        Two2 d1 = new Two2("def", 123);
        Three3 d2 = new Three3("ghi", 'Z');
        b.show();
        d1.show();
        d2.show();
        One1 ref;
        ref = d1;
        ref.show();
        ref = d2;
        ref.show();
    }
}
