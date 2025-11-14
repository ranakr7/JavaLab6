import java.util.Arrays;

public class Task1C {

    public static void runTask() {
        System.out.println("==============================================");
        System.out.println("     TASK 1.C.: BUBBLE SORT OPTIMIZASYONU     ");
        System.out.println("==============================================");

        int[] numbers = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        int n = numbers.length;
        int counter = 0;

        System.out.println("Before: " + Arrays.toString(numbers));

        // Optimizasyonlu Bubble Sort Algoritması

        for (int i = 0; i < n - 1; i++) {
            counter++; // Dış döngü sayımı

            // OPTİMİZASYON: İç döngü, her seferinde bir eksik eleman kontrol eder (n - 1 - i)
            for (int j = 0; j < n - 1 - i; j++) {
                counter++; // İç döngü sayımı

                counter++; // If koşulu sayımı
                if (numbers[j] > numbers[j+1]) {

                    // Swap (Yer değiştirme)
                    int temp = numbers[j];
                    numbers[j] = numbers[j+1];
                    numbers[j+1] = temp;
                }
            }
        }

        System.out.println("After:  " + Arrays.toString(numbers));
        System.out.println("Number of actions: " + counter); // Beklenen sonuç: 99
        System.out.println("----------------------------------------------");
    }
}
