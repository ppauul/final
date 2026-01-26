package lab8;
import java.io.*;
import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) throws IOException
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите 5 чисел через пробел:");
        String numbersInput = scanner.nextLine();
        String[] numbersStr = numbersInput.split(" ");
        // Создаем файл
        PrintWriter writer = new PrintWriter("numbers.txt");
        writer.println("Первая строка");
        writer.println("Вторая строка");
        for (String num : numbersStr)
        {
            writer.println(num);
        }
        writer.close();
        // Читаем и обрабатываем
        BufferedReader reader = new BufferedReader(new FileReader("numbers.txt"));
        PrintWriter result = new PrintWriter("filtered.txt");
        // Пропускаем первую строку
        reader.readLine();
        // Вторая строка
        result.println(reader.readLine());
        // Числа
        String line;
        System.out.print("Положительные числа: ");
        while ((line = reader.readLine()) != null)
        {
            double num = Double.parseDouble(line);
            if (num > 0)
            {
                result.println(num);
                System.out.print(num + " ");
            }
        }
        reader.close();
        result.close();
        scanner.close();
        System.out.println("\n\nРезультат в файле filtered.txt");
    }
}
