import java.util.Scanner;

public class ConvertCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Создаём Scanner для ввода
        System.out.print("Введите строку: ");
        String input = sc.nextLine(); // Читаем строку от пользователя

        // Преобразуем строку в верхний и нижний регистр
        String upper = input.toUpperCase();
        String lower = input.toLowerCase();

        // Выводим результат
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
    }
}

