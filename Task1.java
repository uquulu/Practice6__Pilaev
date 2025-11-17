import java.util.Random;

public class Task1 {
    public static void main(String[] args) {

        int size = 20;
        int[] arr = new int[size];

        Random rnd = new Random();

        int even = 0;
        int odd = 0;

        for (int i = 0; i < size; i++) {
            arr[i] = rnd.nextInt(100);
            if (arr[i] % 2 == 0) even++;
            else odd++;
        }

        System.out.println("Масив:");
        for (int num : arr) System.out.print(num + " ");

        System.out.println("\nКількість парних: " + even);
        System.out.println("Кількість непарних: " + odd);
    }
}
