import java.util.Scanner;

public class StringLength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Создаём Scanner для ввода
        System.out.print("Введите строку: ");
        String input = sc.nextLine(); // Читаем строку от пользователя

        int length = input.length(); // Получаем длину строки
        System.out.println("Length = " + length); // Выводим результат
    }
}
