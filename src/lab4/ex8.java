package lab4;
import java.util.Scanner;
public class ex8 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите текст для шифрования:");
        String t = scanner.nextLine();
        System.out.println("Введите ключ:");
        int k = scanner.nextInt();
        scanner.nextLine();
        String encryptedText = encrypt(t, k);
        System.out.println("Текст после преобразования: " + encryptedText);

        while (true)
        {
            System.out.println("Выполнить обратное преобразование? (y/n)");
            String a = scanner.nextLine().toLowerCase();

            if (a.equals("y"))
            {
                String decryptedText = decrypt(encryptedText, k);
                System.out.println("Текст после обратного преобразования: " + decryptedText);
                break;
            }
            else if (a.equals("n"))
            {
                System.out.println("До свидания!");
                break;
            }
            else
            {
                System.out.println("Введите корректный ответ");
            }
        }
        scanner.close();
    }

    public static String encrypt(String t, int k)
    {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < t.length(); i++)
        {
            char ch = t.charAt(i);
            char en = (char) (ch + k);
            result.append(en);
        }
        return result.toString();
    }

    public static String decrypt(String t, int k)
    {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < t.length(); i++)
        {
            char ch = t.charAt(i);
            char decr = (char) (ch - k);
            result.append(decr);
        }
        return result.toString();
    }

}
