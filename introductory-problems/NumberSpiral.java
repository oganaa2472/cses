import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class NumberSpiral {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());
        
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long y = Long.parseLong(st.nextToken());
            long x = Long.parseLong(st.nextToken());
            
            long L = Math.max(y, x);
            long ans;
            
            if (L % 2 == 0) {
                if (y == L) {
                    ans = L * L - x + 1;
                } else {
                    ans = (L - 1) * (L - 1) + y;
                }
            } else {
                if (x == L) {
                    ans = L * L - y + 1;
                } else {
                    ans = (L - 1) * (L - 1) + x;
                }
            }
            
            sb.append(ans).append('\n');
        }
        
        System.out.print(sb.toString());
    }
}