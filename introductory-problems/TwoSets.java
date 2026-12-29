import java.util.Scanner;

public class TwoSets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();

        long S = n * (n + 1) / 2;
        if (S % 2 != 0) {
            System.out.println("NO");
            return;
        }

        long target = S / 2;
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();
        int countA = 0;
        int countB = 0;

        for (long i = n; i >= 1; i--) {
            if (i <= target) {
                a.append(i).append(' ');
                countA++;
                target -= i;
            } else {
                b.append(i).append(' ');
                countB++;
            }
        }

        System.out.println("YES");
        System.out.println(countA);
        System.out.println(a);
        System.out.println(countB);
        System.out.println(b);
    }
}