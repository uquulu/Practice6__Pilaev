import java.util.Scanner;
import java.util.Random;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.print("Введіть розмір масиву: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++)
            arr[i] = rnd.nextInt(50);

        System.out.print("Введіть значення, яке потрібно замінити: ");
        int oldValue = sc.nextInt();

        System.out.print("Введіть нове значення: ");
        int newValue = sc.nextInt();

        System.out.println("Початковий масив:");
        for (int x : arr) System.out.print(x + " ");

        for (int i = 0; i < size; i++)
            if (arr[i] == oldValue) arr[i] = newValue;

        System.out.println("\nОновлений масив:");
        for (int x : arr) System.out.print(x + " ");
    }
}