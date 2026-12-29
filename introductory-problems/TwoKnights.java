import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TwoKnights {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        int n = Integer.parseInt(line.trim());
        StringBuilder sb = new StringBuilder();

        for (long k = 1; k <= n; k++) {
            long totalPairs = (k * k) * (k * k - 1) / 2;
            long attackingPairs = 4L * (k - 1) * (k - 2);
            long safePairs = totalPairs - attackingPairs;
            sb.append(safePairs).append('\n');
        }

        System.out.print(sb.toString());
    }
}