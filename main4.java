import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть шестизначне число: ");
        int num = scanner.nextInt();

        if (num < 100000 || num > 999999) {
            System.out.println("Помилка: введіть шестизначне число!");
        } else {
            int d1 = num / 100000;
            int d2 = (num / 10000) % 10;
            int d3 = (num / 1000) % 10;
            int d4 = (num / 100) % 10;
            int d5 = (num / 10) % 10;
            int d6 = num % 10;

            int result = d6 * 100000 +
                         d5 * 10000 +
                         d3 * 1000 +
                         d4 * 100 +
                         d2 * 10 +
                         d1;

            System.out.println("Результат: " + result);
        }
    }
}