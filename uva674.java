package cpe;
import java.io.BufferedReader;
import java.io.InputStreamReader;
public class uva674 {
    static final int MAX = 7489;

    public static void main(String[] args) throws Exception {
        int[] coins = {1, 5, 10, 25, 50};
        long[] dp = new long[MAX + 1];
        dp[0] = 1;

        for (int coin : coins) {
            for (int i = coin; i <= MAX; i++) {
                dp[i] += dp[i - coin];
            }
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            int n = Integer.parseInt(line);
            out.append(dp[n]).append('\n');
        }
        System.out.print(out.toString());
    }
}
