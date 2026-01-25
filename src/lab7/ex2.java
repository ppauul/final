package lab7;

class SuperClass
{
    private String text;
    public SuperClass(String text)
    {
        this.text = text;
    }
    public void setValue(String text)
    {
        this.text = text;
    }
    public int getLength()
    {
        return text.length();
    }
}
class SubClass extends SuperClass
{
    public int number;
    public SubClass(int number, String text)
    {
        super(text);
        this.number = number;
    }
    public void setValue()
    {
        super.setValue("");
        this.number = 0;
    }
    public void setValue(String text)
    {
        super.setValue(text);
    }
    public void setValue(int number)
    {
        this.number = number;
    }
    public void setValue(String text, int number)
    {
        super.setValue(text);
        this.number = number;
    }
}
public class ex2
{
    public static void main(String[] args)
    {

    }
}