package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
public class uva11413 {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static String nextToken() throws Exception {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    private static boolean canFill(int[] vessels, int m, long maxCap) {
        int containers = 1;
        long current = 0;
        for (int v : vessels) {
            if (v > maxCap) return false;
            if (current + v > maxCap) {
                containers++;
                current = v;
                if (containers > m) return false;
            } else {
                current += v;
            }
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
        StringBuilder out = new StringBuilder();
        while (true) {
            String nTok = nextToken();
            if (nTok == null) break;
            int n = Integer.parseInt(nTok);
            int m = Integer.parseInt(nextToken());

            int[] vessels = new int[n];
            long low = 0;
            long high = 0;
            for (int i = 0; i < n; i++) {
                vessels[i] = Integer.parseInt(nextToken());
                if (vessels[i] > low) low = vessels[i];
                high += vessels[i];
            }

            if (m >= n) {
                out.append(low).append("\n");
                continue;
            }

            long ans = high;
            while (low <= high) {
                long mid = low + (high - low) / 2;
                if (canFill(vessels, m, mid)) {
                    ans = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            out.append(ans).append("\n");
        }
        System.out.print(out.toString());
    }
}
