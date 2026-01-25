package lab6;

public class ex1 {
    char symb;
    String text;
    void set(char a)
    {
        symb = a;
    }
    void set(String s)
    {
        text = s;
    }
    void set(char[] massiv)
    {
        if (massiv.length == 1)
        {
            symb = massiv[0];
        } else
        {
            text = new String(massiv);
        }
    }
    public static void main(String[] args)
    {
        ex1 obj = new ex1();
        obj.set('A');
        System.out.println("Буква: " + obj.symb);
        obj.set("Знаешь всё ещё будет");
        System.out.println("Слово: " + obj.text);
        char[] one = {'B'};
        obj.set(one);
        System.out.println("Буква из массива: " + obj.symb);
        char[] many = {'b', 'e', 'e', 'r'};
        obj.set(many);
        System.out.println("Слово из массива: " + obj.text);
    }
}
