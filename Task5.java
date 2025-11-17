import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        int[] arr = new int[15];
        for (int i = 0; i < arr.length; i++)
            arr[i] = rnd.nextInt(100);

        System.out.println("Початковий масив:");
        System.out.println(Arrays.toString(arr));

        System.out.print("Сортувати (1 - зростання, 2 - спадання): ");
        int choice = sc.nextInt();

        Arrays.sort(arr);

        if (choice == 1) {
            System.out.println("Відсортовано за зростанням:");
            System.out.println(Arrays.toString(arr));
        } else {

            int[] reversed = new int[arr.length];
            for (int i = 0; i < arr.length; i++)
                reversed[i] = arr[arr.length - 1 - i];

            System.out.println("Відсортовано за спаданням:");
            System.out.println(Arrays.toString(reversed));
        }
    }
}