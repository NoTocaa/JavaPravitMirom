package Labs6;
import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        int m = scanner.nextInt();
        for (int i = 0; i < m; i++) {
            int target = scanner.nextInt();
            int answer = findNearest(numbers, target);

            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(answer);
        }
        System.out.println();
    }

    private static int findNearest(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (numbers[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        int position = left;
        if (position == 0) {
            return numbers[0];
        }
        if (position == numbers.length) {
            return numbers[position - 1];
        }

        int before = numbers[position - 1];
        int after = numbers[position];
        long leftDistance = (long) target - before;
        long rightDistance = (long) after - target;

        if (leftDistance <= rightDistance) {
            return before;
        }
        return after;
    }
}