package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;
public class uva10020 {
	static class Segment {
        int l, r;
        Segment(int l, int r) {
            this.l = l;
            this.r = r;
        }
    }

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
        int cases = Integer.parseInt(tTok);

        StringBuilder out = new StringBuilder();

        for (int tc = 0; tc < cases; tc++) {
            int m = Integer.parseInt(nextToken());
            List<Segment> segs = new ArrayList<>();

            while (true) {
                int l = Integer.parseInt(nextToken());
                int r = Integer.parseInt(nextToken());
                if (l == 0 && r == 0) break;
                if (r > 0 && l < m) {
                    segs.add(new Segment(l, r));
                }
            }

            segs.sort(Comparator.comparingInt((Segment s) -> s.l)
                    .thenComparing((Segment s) -> s.r, Comparator.reverseOrder()));

            int coveredEnd = 0;
            int idx = 0;
            int n = segs.size();
            List<Segment> chosen = new ArrayList<>();
            boolean possible = true;

            while (coveredEnd < m) {
                int bestR = coveredEnd;
                Segment bestSeg = null;

                while (idx < n && segs.get(idx).l <= coveredEnd) {
                    Segment cur = segs.get(idx);
                    if (cur.r > bestR) {
                        bestR = cur.r;
                        bestSeg = cur;
                    }
                    idx++;
                }

                if (bestSeg == null) {
                    possible = false;
                    break;
                }

                chosen.add(bestSeg);
                coveredEnd = bestR;
            }

            if (tc > 0) {
                out.append("\n");
            }

            if (!possible) {
                out.append("0\n");
            } else {
                out.append(chosen.size()).append("\n");
                for (Segment s : chosen) {
                    out.append(s.l).append(" ").append(s.r).append("\n");
                }
            }
        }

        System.out.print(out.toString());
    }
}
