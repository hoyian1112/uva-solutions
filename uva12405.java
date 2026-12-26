package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
public class uva12405 {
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
        String tTok = nextToken();
        if (tTok == null) return;
        int t = Integer.parseInt(tTok);
        StringBuilder out = new StringBuilder();

        for (int tc = 1; tc <= t; tc++) {
            int n = Integer.parseInt(nextToken());
            String field = nextToken();
            int i = 0, count = 0;

            while (i < n) {
                if (field.charAt(i) == '#') {
                    i++;
                } else {
                    count++;
                    i += 3;
                }
            }
            out.append("Case ").append(tc).append(": ").append(count).append("\n");
        }
        System.out.print(out.toString());
    }
}