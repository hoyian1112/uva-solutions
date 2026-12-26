package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
public class uva12032 {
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

    static boolean canClimb(int[] rungs, int k) {
        int prev = 0;
        for (int h : rungs) {
            int diff = h - prev;
            if (diff > k) return false;
            if (diff == k) k--;
            prev = h;
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
        String tTok = nextToken();
        if (tTok == null) return;
        int t = Integer.parseInt(tTok);
        StringBuilder out = new StringBuilder();

        for (int tc = 1; tc <= t; tc++) {
            int n = Integer.parseInt(nextToken());
            int[] rungs = new int[n];
            int prev = 0, maxDiff = 0;
            for (int i = 0; i < n; i++) {
                rungs[i] = Integer.parseInt(nextToken());
                maxDiff = Math.max(maxDiff, rungs[i] - prev);
                prev = rungs[i];
            }

            int lo = maxDiff, hi = 10_000_005, ans = hi;
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                if (canClimb(rungs, mid)) {
                    ans = mid;
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
            out.append("Case ").append(tc).append(": ").append(ans).append("\n");
        }
        System.out.print(out.toString());
    }
}
