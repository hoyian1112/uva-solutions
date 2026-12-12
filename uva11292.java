package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;
public class uva11292 {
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

    public static void main(String[] args) throws Exception {
        StringBuilder out = new StringBuilder();

        while (true) {
            String nTok = nextToken();
            String mTok = nextToken();
            if (nTok == null || mTok == null) break;

            int n = Integer.parseInt(nTok);
            int m = Integer.parseInt(mTok);
            if (n == 0 && m == 0) break;

            int[] heads = new int[n];
            int[] knights = new int[m];

            for (int i = 0; i < n; i++) {
                heads[i] = Integer.parseInt(nextToken());
            }
            for (int j = 0; j < m; j++) {
                knights[j] = Integer.parseInt(nextToken());
            }

            if (m < n) {
                out.append("Loowater is doomed!\n");
                continue;
            }

            Arrays.sort(heads);
            Arrays.sort(knights);

            int hIdx = 0;
            int kIdx = 0;
            long totalCost = 0;

            while (hIdx < n && kIdx < m) {
                if (knights[kIdx] >= heads[hIdx]) {
                    totalCost += knights[kIdx];
                    hIdx++;
                    kIdx++;
                } else {
                    kIdx++;
                }
            }

            if (hIdx == n) {
                out.append(totalCost).append("\n");
            } else {
                out.append("Loowater is doomed!\n");
            }
        }

        System.out.print(out.toString());
    }
}
