import java.util.Arrays;

public class Task1D {

    public static void runTask() {
        System.out.println("==============================================");
        System.out.println("     TASK 1.D.: BUBBLE SORT ERKEN CIKIS       ");
        System.out.println("==============================================");

        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; // Zaten sıralı dizi
        int n = numbers.length;
        int counter = 0;
        boolean isSorted;

        System.out.println("Before: " + Arrays.toString(numbers));

        for (int i = 0; i < n - 1; i++) {
            isSorted = true;
            counter++;

            for (int j = 0; j < n - 1 - i; j++) {
                counter++;

                counter++;
                if (numbers[j] > numbers[j+1]) {

                    int temp = numbers[j];
                    numbers[j] = numbers[j+1];
                    numbers[j+1] = temp;

                    isSorted = false;
                }
            }


            if (isSorted) {
                break;
            }
        }

        System.out.println("After:  " + Arrays.toString(numbers));
        System.out.println("Number of actions: " + counter); // Çıktı: 10
        System.out.println("----------------------------------------------");
    }
}