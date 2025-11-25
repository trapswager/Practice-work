import java.util.Scanner;

public class CheckEquality {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите первую строку: ");
        String str1 = sc.nextLine();

        System.out.print("Введите вторую строку: ");
        String str2 = sc.nextLine();

        // Сравнение с помощью equals()
        if (str1.equals(str2)) {
            System.out.println("С помощью equals(): строки равны");
        } else {
            System.out.println("С помощью equals(): строки не равны");
        }

        // Сравнение с помощью ==
        if (str1 == str2) {
            System.out.println("С помощью '==': строки равны");
        } else {
            System.out.println("С помощью '==': строки не равны");
        }
    }
}
