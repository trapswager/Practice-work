import java.util.Scanner;

public class CharacterAtIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String input = sc.nextLine();

        System.out.print("Введите индекс: ");
        int index = sc.nextInt();

        // Проверяем корректность индекса
        if (index >= 0 && index < input.length()) {
            char ch = input.charAt(index);
            System.out.println("Символ на позиции " + index + " : " + ch);
        } else {
            System.out.println("Ошибка: индекс выходит за пределы строки!");
        }
    }
}
