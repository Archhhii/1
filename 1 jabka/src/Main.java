import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final int CURRENT_YEAR = 2026;
        System.out.println("Введите ваш год рождения");
        Scanner in = new Scanner(System.in);
        int birthYear = in.nextInt();
        int age = CURRENT_YEAR - birthYear;
        if (birthYear > CURRENT_YEAR) {
            System.out.println("Неправильный год, введите еще раз: ");
            birthYear = in.nextInt();
        }
        System.out.println("Ваш возраст: " + age);
        if (age < 18) {
            System.out.println("Вы несовершеннолетний");
        } else if (age >= 18 && age < 65) {
            System.out.println("Вы взрослый");
        } else {
            System.out.println("Вы пенсионер");
        }
    }
}
