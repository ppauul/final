package lab8;
import java.io.*;
import java.util.*;
public class ex3 {
    public static void main(String[] args) throws IOException {
        //Создаем исходный файл с текстом
        PrintWriter sourceWriter = new PrintWriter("source_text.txt", "UTF-8");
        sourceWriter.println("А судьи кто? — За древностию лет");
        sourceWriter.println("К свободной жизни их вражда непримирима,");
        sourceWriter.println("Сужденья черпают из забытых газет");
        sourceWriter.println("Времен Очаковских и покоренья Крыма;");
        sourceWriter.close();
        //Читаем из файла
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream("source_text.txt"), "UTF-8"));
        //Создаем результирующий файл
        PrintWriter result = new PrintWriter("result.txt", "UTF-8");
        String line;
        int lineNumber = 0;
        while ((line = reader.readLine()) != null) {
            lineNumber++;
            // Убираем знаки препинания для чистоты
            String cleanLine = line.replaceAll("[.,;:!?]", "");
            String[] words = cleanLine.split("\\s+");
            List<String> consonantWords = new ArrayList<>();
            // Ищем слова на согласные
            for (String word : words) {
                if (!word.isEmpty()) {
                    char first = Character.toLowerCase(word.charAt(0));
                    if ("бвгджзйклмнпрстфхцчшщ".indexOf(first) >= 0) {
                        consonantWords.add(word);
                    }
                }
            }
            // Записываем в результат, если нашли слова
            if (!consonantWords.isEmpty()) {
                // Записываем номер строки
                result.println("Строка " + lineNumber);
                // Записываем количество слов
                result.println("Количество слов на согласную: " + consonantWords.size());
                // Записываем сами слова (главное требование!)
                result.print("Слова: ");
                for (int i = 0; i < consonantWords.size(); i++) {
                    result.print(consonantWords.get(i));
                    if (i < consonantWords.size() - 1) {
                        result.print(", ");
                    }
                }
                result.println("\n");
                // Вывод в консоль для проверки
                System.out.println("Строка " + lineNumber + ": " + consonantWords.size() + " слов");
                System.out.println("Слова: " + String.join(", ", consonantWords));
                System.out.println();
            }
        }
        reader.close();
        result.close();
        System.out.println("Результат записан в result.txt");
    }
}
