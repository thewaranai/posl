import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        int[] numbers = new int[1000];
        ThreadLocalRandom random = ThreadLocalRandom.current();

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(0, 10001);
        }

        System.out.println("Вся последовательность из 1000 чисел:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println("\n");

        int minAll = Integer.MAX_VALUE;
        int min3 = Integer.MAX_VALUE;
        int min7 = Integer.MAX_VALUE;
        int min21 = Integer.MAX_VALUE;
        int sMinAll = Integer.MAX_VALUE;

        for (int x : numbers) {
            if (x < minAll) {
                sMinAll = minAll;
                minAll = x;
            } else if (x < sMinAll) {
                sMinAll = x;
            }

            if (x % 3 == 0 && x < min3) {
                min3 = x;
            }

            if (x % 7 == 0 && x < min7) {
                min7 = x;
            }

            if (x % 21 == 0 && x < min21) {
                min21 = x;
            }
        }

        long result = Long.MAX_VALUE;

        if (min21 != Integer.MAX_VALUE) {
            if (minAll != Integer.MAX_VALUE && min21 != minAll) {
                result = Math.min(result, (long) min21 * minAll);
            }
            if (sMinAll != Integer.MAX_VALUE && min21 != sMinAll) {
                result = Math.min(result, (long) min21 * sMinAll);
            }
        }

        if (min3 != Integer.MAX_VALUE && min7 != Integer.MAX_VALUE && min3 != min7) {
            result = Math.min(result, (long) min3 * min7);
        }

        if (result == Long.MAX_VALUE) {
            System.out.println("Результат R: -");
        } else {
            System.out.println("Результат R: " + result);
        }
    }
}