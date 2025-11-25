import java.util.Scanner;

public class ReplaceWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите текст: ");
        String text = sc.nextLine();

        // Заменяем все вхождения "Java" на "Python"
        String replacedText = text.replace("Java", "Python");

        System.out.println("Результат: " + replacedText);
    }
}
