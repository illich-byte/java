import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть номер місяця: ");
        int month = scanner.nextInt();

        if (month == 1 || month == 2 || month == 12) {
            System.out.println("Зима");
        } else if (month >= 3 && month <= 5) {
            System.out.println("Весна");
        } else if (month >= 6 && month <= 8) {
            System.out.println("Літо");
        } else if (month >= 9 && month <= 11) {
            System.out.println("Осінь");
        } else {
            System.out.println("Помилка: введіть число від 1 до 12");
        }
    }
}