import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TrailingZero {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        long n = Long.parseLong(line.trim());
        long trailingZeros = 0;

        while (n >= 5) {
            n /= 5;
            trailingZeros += n;
        }

        System.out.println(trailingZeros);
    }
}