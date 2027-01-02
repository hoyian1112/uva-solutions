package cpe;
import java.io.BufferedReader;
import java.io.InputStreamReader;
public class uva10405 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        String s1;

        while ((s1 = br.readLine()) != null) {
            String s2 = br.readLine();
            if (s2 == null) break;

            int n = s1.length();
            int m = s2.length();
            int[][] dp = new int[n + 1][m + 1];

            for (int i = 1; i <= n; i++) {
                char c1 = s1.charAt(i - 1);
                for (int j = 1; j <= m; j++) {
                    if (c1 == s2.charAt(j - 1)) {
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    } else {
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }
            out.append(dp[n][m]).append('\n');
        }
        System.out.print(out.toString());
    }
}