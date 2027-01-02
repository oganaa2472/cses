
import java.util.*;

public class CreatingStrings {

    static char[] chars;
    static boolean[] used;
    static StringBuilder current = new StringBuilder();
    static List<String> result = new ArrayList<>();

    static void generate() {

        // Base case
        if (current.length() == chars.length) {
            result.add(current.toString());
            return;
        }

        for (int i = 0; i < chars.length; i++) {

            // Already used
            if (used[i]) {
                continue;
            }

            // Skip duplicate characters
            if (i > 0 &&
                chars[i] == chars[i - 1] &&
                !used[i - 1]) {
                continue;
            }

            used[i] = true;
            current.append(chars[i]);

            generate();

            // Backtracking
            current.deleteCharAt(current.length() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        chars = s.toCharArray();
        Arrays.sort(chars);

        used = new boolean[chars.length];

        generate();

        System.out.println(result.size());

        for (String str : result) {
            System.out.println(str);
        }
    }
}
