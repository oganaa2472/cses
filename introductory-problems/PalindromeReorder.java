
import java.util.Scanner;

public class PalindromeReorder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        int[] freq = new int[26];

        // 1. Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'A']++;
        }

        // 2. Check how many characters have odd frequency
        int oddCount = 0;
        int middle = -1;

        for (int i = 0; i < 26; i++) {
            if (freq[i] % 2 == 1) {
                oddCount++;
                middle = i;
            }
        }

        // 3. More than one odd frequency -> impossible
        if (oddCount > 1) {
            System.out.println("NO SOLUTION");
            return;
        }

        // 4. Build the first half
        StringBuilder left = new StringBuilder();

        for (int i = 0; i < 26; i++) {
            int count = freq[i] / 2;

            for (int j = 0; j < count; j++) {
                left.append((char) ('A' + i));
            }
        }

        // 5. Build the middle character
        StringBuilder mid = new StringBuilder();

        if (middle != -1) {
            mid.append((char) ('A' + middle));
        }

        // 6. Build palindrome
        StringBuilder right = new StringBuilder(left).reverse();

        System.out.println(left.toString() + mid + right);
    }
}
