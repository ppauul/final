package lab7;

class first
{
    private String text;
    public first (String t)
    {
        text = t;
    }
    public String toString()
    {
        return "First: " + text;
    }
}
class Second extends first
{
    private String secondText;
    public Second(String t)
    {
        super(t);
        secondText = "";
    }
    public Second(String t1, String t2)
    {
        super(t1);
        secondText = t2;
    }
    public String toString()
    {
        String parentStr = super.toString();
        String textFromParent = parentStr.substring(12);
        return "Second: " + textFromParent + ", " + secondText;
    }
}
public class ex1
{
    public static void main(String[] args)
    {
        first obj1 = new first("Текст1");
        System.out.println(obj1);
        Second obj2 = new Second("Текст2");
        System.out.println(obj2);
        Second obj3 = new Second("Текст3", "Текст4");
        System.out.println(obj3);
    }
}