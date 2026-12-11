import java.util.Arrays;

public class Main2 {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int sum = 0;
        int count = 0;
        System.out.println(Arrays.toString(numbers));

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                sum += numbers[i];
            } else {
                count += 1;
            }

        }
        System.out.println("Сумма четных чисел: " + sum);
        System.out.println("Количество нечетных чисел: " + count);

    }
}
