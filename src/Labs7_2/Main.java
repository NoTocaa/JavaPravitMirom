package Labs7_2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        try (Scanner input = new Scanner(new File("lis-input.txt"))) {
            int n = input.nextInt();
            long[] a = new long[n];

            for (int i = 0; i < n; i++) {
                a[i] = input.nextLong();
            }

            long[] result = findLis(a);

            try (PrintWriter output = new PrintWriter("lis-output.txt")) {
                output.println(result.length);

                for (int i = 0; i < result.length; i++) {
                    if (i > 0) {
                        output.print(" ");
                    }
                    output.print(result[i]);
                }

                output.println();
            }
        }
    }

    static long[] findLis(long[] a) {
        if (a.length == 0) {
            return new long[0];
        }

        int[] length = new int[a.length];
        int[] previous = new int[a.length];
        int bestEnd = 0;

        for (int i = 0; i < a.length; i++) {
            length[i] = 1;
            previous[i] = -1;

            for (int j = 0; j < i; j++) {
                if (a[j] < a[i] && length[j] + 1 > length[i]) {
                    length[i] = length[j] + 1;
                    previous[i] = j;
                }
            }

            if (length[i] > length[bestEnd]) {
                bestEnd = i;
            }
        }

        long[] result = new long[length[bestEnd]];
        int current = bestEnd;

        for (int p = result.length - 1; p >= 0; p--) {
            result[p] = a[current];
            current = previous[current];
        }

        return result;
    }
}
