package Labs8_1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StreamTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        StreamTokenizer input = new StreamTokenizer(
                new BufferedReader(new InputStreamReader(System.in))
        );
        BufferedWriter output = new BufferedWriter(
                new OutputStreamWriter(System.out)
        );

        input.nextToken();
        int n = (int) input.nval;
        int[] prefix = new int[n + 1];

        for (int k = 0; k < n; k++) {
            input.nextToken();
            int value = (int) input.nval;
            prefix[k + 1] = prefix[k] + value;
        }

        while (input.nextToken() != StreamTokenizer.TT_EOF) {
            int i = (int) input.nval;

            input.nextToken();
            int j = (int) input.nval;

            int sum = prefix[j + 1] - prefix[i];
            output.write(Integer.toString(sum));
            output.newLine();
        }

        output.flush();
    }
}