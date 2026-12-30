
import java.util.*;

public class GreyCode {

    static List<String> generate(int n) {

        // Base case
        if (n == 1) {
            return Arrays.asList("0", "1");
        }

        // Recursive call
        List<String> prev = generate(n - 1);

        List<String> result = new ArrayList<>();

        // First half: add 0
        for (String s : prev) {
            result.add("0" + s);
        }

        // Second half: reverse order and add 1
        for (int i = prev.size() - 1; i >= 0; i--) {
            result.add("1" + prev.get(i));
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        List<String> result = generate(n);

        for (String s : result) {
            System.out.println(s);
        }
    }
}
