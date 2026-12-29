
import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long arithmeticSum = n * (n + 1) / 2;
        long sum = 0;
        for (long i = 1; i < n; i++) {
            long a = sc.nextLong();
            sum += a;
        }
        System.out.println(arithmeticSum - sum); // Print the missing number
        sc.close();
    }
}
