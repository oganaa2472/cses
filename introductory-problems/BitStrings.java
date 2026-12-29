
import java.util.Scanner;

public class BitStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long mod = 1000000007;

        long result = 1,base = 2;
        while (n > 0) {
            if ((n & 1) == 1) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            n >>= 1;
        }
        System.out.println(result);
        sc.close();
    }
}
