import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість метрів: ");
        double meters = scanner.nextDouble();

        System.out.println("Оберіть одиницю для переведення:");
        System.out.println("1 - милі");
        System.out.println("2 - дюйми");
        System.out.println("3 - ярди");

        int choice = scanner.nextInt();

        if (choice == 1) {
            double miles = meters * 0.000621371;
            System.out.println("Милі: " + miles);
        } else if (choice == 2) {
            double inches = meters * 39.37;
            System.out.println("Дюйми: " + inches);
        } else if (choice == 3) {
            double yards = meters * 1.09361;
            System.out.println("Ярди: " + yards);
        } else {
            System.out.println("Помилка: неправильний вибір!");
        }
    }
}