import java.util.Arrays;

public class Task1A {

    public static void runTask() {
        System.out.println("==============================================");
        System.out.println("      TASK 1.A.: DIZIDE TEK ADIM YER DEGISTIRME");
        System.out.println("==============================================");

        int[] array = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};

        System.out.println("Before: " + Arrays.toString(array));

        for (int j = 0; j < array.length - 1; j++) {

            if (array[j] > array[j+1]) {

                int greater = array[j];
                array[j] = array[j+1];
                array[j+1] = greater;
            }
        }

        System.out.println("After:  " + Arrays.toString(array));
        System.out.println("----------------------------------------------");
    }
}