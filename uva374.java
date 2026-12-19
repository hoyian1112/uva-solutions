package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
public class uva374 {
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

    private static long bigMod(long base, long exp, long mod) {
        if (mod == 1) return 0;
        long result = 1 % mod;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }

    public static void main(String[] args) throws Exception {
        StringBuilder out = new StringBuilder();
        while (true) {
            String bTok = nextToken();
            if (bTok == null) break;
            long b = Long.parseLong(bTok);
            long p = Long.parseLong(nextToken());
            long m = Long.parseLong(nextToken());

            out.append(bigMod(b, p, m)).append("\n");
        }
        System.out.print(out.toString());
    }
}
