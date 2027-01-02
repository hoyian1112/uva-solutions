package cpe;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;
public class uva10986 {
	static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class Node implements Comparable<Node> {
        int v, dist;
        Node(int v, int dist) {
            this.v = v;
            this.dist = dist;
        }
        public int compareTo(Node o) {
            return Integer.compare(this.dist, o.dist);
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

        for (int tc = 1; tc <= cases; tc++) {
            int n = Integer.parseInt(nextToken());
            int m = Integer.parseInt(nextToken());
            int s = Integer.parseInt(nextToken());
            int t = Integer.parseInt(nextToken());

            List<List<Edge>> adj = new ArrayList<>(n);
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

            for (int i = 0; i < m; i++) {
                int u = Integer.parseInt(nextToken());
                int v = Integer.parseInt(nextToken());
                int w = Integer.parseInt(nextToken());
                adj.get(u).add(new Edge(v, w));
                adj.get(v).add(new Edge(u, w));
            }

            final int INF = Integer.MAX_VALUE / 4;
            int[] dist = new int[n];
            Arrays.fill(dist, INF);
            dist[s] = 0;

            PriorityQueue<Node> pq = new PriorityQueue<>();
            pq.offer(new Node(s, 0));

            while (!pq.isEmpty()) {
                Node cur = pq.poll();
                if (cur.dist > dist[cur.v]) continue;
                if (cur.v == t) break;

                for (Edge e : adj.get(cur.v)) {
                    int nd = cur.dist + e.weight;
                    if (nd < dist[e.to]) {
                        dist[e.to] = nd;
                        pq.offer(new Node(e.to, nd));
                    }
                }
            }

            out.append("Case #").append(tc).append(": ");
            if (dist[t] == INF) out.append("unreachable\n");
            else out.append(dist[t]).append('\n');
        }
        System.out.print(out.toString());
    }
}
