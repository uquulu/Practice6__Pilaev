public class Task4 {
    public static void main(String[] args) {

        int count = 0;

        for (int angle = 0; angle <= 90; angle++) {

            double sinValue = Math.sin(Math.toRadians(angle));
            System.out.printf("sin(%d°)=%.5f   ", angle, sinValue);

            count++;
            if (count == 10) {
                System.out.println();
                count = 0;
            }
        }
    }
}