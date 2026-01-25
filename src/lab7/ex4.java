package lab7;

class A
{
    public char c;
    public A(char c) // Конструктор с параметром
    {
        this.c = c;
    }
    public A(A obj) // Конструктор создания копии
    {
        this.c = obj.c;
    }
}
class B extends A
{
    public String s;
    public B(char c, String s) // Конструктор с параметрами
    {
        super(c);
        this.s = s;
    }
    public B(B obj) // Конструктор создания копии
    {
        super(obj);
        this.s = obj.s;
    }
}
class C extends B
{
    public int n;
    public C(char c, String s, int n) // Конструктор с параметрами
    {
        super(c, s);
        this.n = n;
    }
    public C(C obj) // Конструктор создания копии
    {
        super(obj);
        this.n = obj.n;
    }
}
public class ex4
{
    public static void main(String[] args)
    {
        // Создаем оригинальные объекты
        A a1 = new A('X');
        B b1 = new B('Y', "текст");
        C c1 = new C('Z', "строка", 100);
        // Создаем копии
        A a2 = new A(a1);
        B b2 = new B(b1);
        C c2 = new C(c1);
        // Проверяем
        System.out.println("a1.c = " + a1.c);
        System.out.println("a2.c = " + a2.c);
        System.out.println("b1.c = " + b1.c + ", b1.s = " + b1.s);
        System.out.println("b2.c = " + b2.c + ", b2.s = " + b2.s);
        System.out.println("c1.c = " + c1.c + ", c1.s = " + c1.s + ", c1.n = " + c1.n);
        System.out.println("c2.c = " + c2.c + ", c2.s = " + c2.s + ", c2.n = " + c2.n);
    }
}