public class Task2 {

    public static void main(String[] args) {

        int[] angles = {60, 70, 50};

        int sum = 0;
        for (int a : angles) sum += a;

        int n = angles.length;
        int required = 180 * (n - 2);

        System.out.println("Сума кутів: " + sum);
        System.out.println("Потрібно для багатокутника: " + required);

        if (sum == required)
            System.out.println("Такий багатокутник МОЖЕ існувати.");
        else
            System.out.println("Такий багатокутник НЕ може існувати.");
    }
}