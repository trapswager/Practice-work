import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите предложение: ");
        String sentence = sc.nextLine();

        // Разделяем строку на слова по пробелу
        String[] words = sentence.split(" ");

        // Количество слов = длина массива
        System.out.println("Количество слов: " + words.length);
    }
}

