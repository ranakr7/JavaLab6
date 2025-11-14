import java.util.Arrays;

public class Task1B {

    public static void runTask() {
        System.out.println("==============================================");
        System.out.println("      TASK 1.B.: BUBBLE SORT VE ISLEM SAYIMI  ");
        System.out.println("==============================================");

        int[] numbers = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        int n = numbers.length;
        int counter = 0;

        System.out.println("Before: " + Arrays.toString(numbers));

        for (int i = 0; i < n - 1; i++) {
            counter++;

            for (int j = 0; j < n - 1 - i; j++) {
                counter++;

                counter++;
                if (numbers[j] > numbers[j+1]) {

                    int temp = numbers[j];
                    numbers[j] = numbers[j+1];
                    numbers[j+1] = temp;
                }
            }
        }

        System.out.println("After:  " + Arrays.toString(numbers));
        System.out.println("Number of actions: " + counter);
        System.out.println("----------------------------------------------");
    }
}