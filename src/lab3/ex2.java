package lab3;
import java.util.Scanner;
public class ex2 {
    public static void main(String[] args)
    {
      Scanner scanner = new Scanner(System.in);
      System.out.print("Введите день недели: ");
      String day = scanner.nextLine().toLowerCase();
      switch (day)
      {
          case "понедельник":
              System.out.print("Это первый день недели по порядку");
              break;
          case "вторник":
              System.out.print("Это второй день недели по порядку");
              break;
          case "среда":
              System.out.print("Это третий день недели по порядку");
              break;
          case "четверг":
              System.out.print("Это четвертый день недели по порядку");
              break;
          case "пятница":
              System.out.print("Это пятый день недели по порядку");
              break;
          case "суббота":
              System.out.print("Это шестой день недели по порядку");
              break;
          case "воскресенье":
              System.out.print("Это седьмой день недели по порядку");
              break;
          default:
              System.out.print("Такого дня недели нет");
              break;
      }
      scanner.close();

    }
}
