import java.util.Scanner;

public class FindSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите основную строку: ");
        String mainString = sc.nextLine();

        System.out.print("Введите слово для поиска: ");
        String word = sc.nextLine();

        // Проверяем, содержится ли слово в основной строке
        if (mainString.contains(word)) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }
    }
}

