import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть перше число: ");
        int a = scanner.nextInt();

        System.out.print("Введіть друге число: ");
        int b = scanner.nextInt();

        System.out.print("Введіть третє число: ");
        int c = scanner.nextInt();

        int result = a * 100 + b * 10 + c;

        System.out.println("Результат: " + result);
    }
}