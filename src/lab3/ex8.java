package lab3;

public class ex8 {
    public static void main(String[] args)
    {
        int s = 10;
        char[] array = new char[s];
        String vowels = "AEIOU";
        char l = 'A';
        for (int i = 0; i < s; l++) {
            if (vowels.indexOf(l) == -1)
            {
                array[i] = l;
                i++;
            }
        }
        System.out.println("Согласные буквы английского алфавита:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
    }
}
