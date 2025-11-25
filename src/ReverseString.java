import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String input = sc.nextLine();

        String reversed = ""; // Здесь будет перевёрнутая строка

        // Цикл от конца строки к началу
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i);
        }

        System.out.println("Перевернутая строка: " + reversed);
    }
}
