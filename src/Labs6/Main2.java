package Labs6;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        long w = scanner.nextLong();
        long h = scanner.nextLong();

        long left = 0;
        long right = n * Math.max(w, h);

        while (right - left > 1) {
            long mid = left + (right - left) / 2;

            if (canFit(mid, n, w, h)) {
                right = mid;
            } else {
                left = mid;
            }
        }

        System.out.println(right);
    }

    private static boolean canFit(long side, long n, long w, long h) {
        long perRow = side / w;
        if (perRow == 0) {
            return false;
        }

        long availableRows = side / h;
        long requiredRows = (n - 1) / perRow + 1;

        return availableRows >= requiredRows;
    }
}