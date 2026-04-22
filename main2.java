import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть число: ");
        double number = scanner.nextDouble();

        System.out.print("Введіть відсоток: ");
        double percent = scanner.nextDouble();

        double result = (number * percent) / 100;

        System.out.println("Результат: " + result);
    }
}