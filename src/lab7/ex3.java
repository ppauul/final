package lab7;

class One
{
    public int x;
    One(int x)
    {
        this.x = x;
    }
    void set(int x)
    {
        this.x = x;
    }
    public String toString()
    {
        return "Один: x = " + x;
    }
}
class Two extends One
{
    public char y;
    Two(int x, char y)
    {
        super(x);
        this.y = y;
    }
    void set(int x, char y)
    {
        this.x = x;
        this.y = y;
    }
    public String toString()
    {
        return "Два: x = " + x + ", y = " + y;
    }
}
class Three extends Two
{
    public String z;
    Three(int x, char y, String z)
    {
        super(x, y);
        this.z = z;
    }
    void set(int x, char y, String z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public String toString()
    {
        return "Три: x = " + x + ", y = " + y + ", z = " + z;
    }
}
public class ex3
{
    public static void main(String[] args)
    {
        One a = new One(1);
        Two b = new Two(2, 'a');
        Three c = new Three(3, 'b', "abc");

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
