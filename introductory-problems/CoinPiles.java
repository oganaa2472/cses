import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CoinPiles {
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
            
            long sum = y + x;
            long ans;
            int total = (int)(sum / 3);
            
            if(sum%3 == 0) {
                if(y >= total && x >= total) {
                    sb.append("YES").append('\n');
                } else {
                    sb.append("NO").append('\n');
                }
         
            }else
            {
                sb.append("NO").append('\n');
            }
            
            
            // sb.append('\n'); // Removed extra newline
        }
        
        System.out.print(sb.toString());
    }
}