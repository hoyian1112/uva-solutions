package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;
public class uva10474 {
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

    private static int lowerBound(int[] arr, int target) {
        int left = 0;
        int right = arr.length; // ·j´M°Ï¶¡ [left, right)
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static void main(String[] args) throws Exception {
        StringBuilder out = new StringBuilder();
        int caseNum = 1;

        while (true) {
            String nTok = nextToken();
            String qTok = nextToken();
            if (nTok == null || qTok == null) break;

            int n = Integer.parseInt(nTok);
            int q = Integer.parseInt(qTok);
            if (n == 0 && q == 0) break;

            int[] marbles = new int[n];
            for (int i = 0; i < n; i++) {
                marbles[i] = Integer.parseInt(nextToken());
            }
            Arrays.sort(marbles);

            out.append("CASE# ").append(caseNum++).append(":\n");
            for (int i = 0; i < q; i++) {
                int query = Integer.parseInt(nextToken());
                int idx = lowerBound(marbles, query);
                if (idx < n && marbles[idx] == query) {
                    out.append(query).append(" found at ").append(idx + 1).append("\n");
                } else {
                    out.append(query).append(" not found\n");
                }
            }
        }

        System.out.print(out.toString());
    }
}
