
import java.util.Scanner;

public class IncreasingArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long[] arr = new long[(int) n];
        for (long i = 0; i < n; i++) {
            arr[(int) i] = sc.nextLong();
        }
        long moves = 0;
        for (long i = 1; i < n; i++) {
            if (arr[(int) i] < arr[(int) i - 1]) {
                moves += arr[(int) i - 1] - arr[(int) i];
                arr[(int) i] = arr[(int) i - 1];
            }
        }
        System.out.println(moves);
        sc.close();
    }
}
