package cpe;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;
public class uva429 {
	static boolean diffByOne(String a, String b) {
        if (a.length() != b.length()) return false;
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                diff++;
                if (diff > 1) return false;
            }
        }
        return diff == 1;
    }

    static int bfs(String start, String end, Map<String, List<String>> adj) {
        if (start.equals(end)) return 0;
        Queue<String> q = new ArrayDeque<>();
        Map<String, Integer> dist = new HashMap<>();

        q.offer(start);
        dist.put(start, 0);

        while (!q.isEmpty()) {
            String cur = q.poll();
            int d = dist.get(cur);
            List<String> neighbors = adj.get(cur);
            if (neighbors == null) continue;

            for (String nxt : neighbors) {
                if (!dist.containsKey(nxt)) {
                    if (nxt.equals(end)) return d + 1;
                    dist.put(nxt, d + 1);
                    q.offer(nxt);
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String first = br.readLine();
        if (first == null) return;
        int cases = Integer.parseInt(first.trim());
        br.readLine(); // 吃掉第一組前的空行

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < cases; tc++) {
            if (tc > 0) out.append('\n');

            List<String> dict = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.equals("*")) break;
                if (!line.isEmpty()) dict.add(line);
            }

            Map<String, List<String>> adj = new HashMap<>();
            for (String w : dict) adj.put(w, new ArrayList<>());
            for (int i = 0; i < dict.size(); i++) {
                String a = dict.get(i);
                for (int j = i + 1; j < dict.size(); j++) {
                    String b = dict.get(j);
                    if (diffByOne(a, b)) {
                        adj.get(a).add(b);
                        adj.get(b).add(a);
                    }
                }
            }

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) break;
                String[] parts = line.split("\\s+");
                String start = parts[0];
                String end = parts[1];
                int steps = bfs(start, end, adj);
                out.append(start).append(' ').append(end).append(' ').append(steps).append('\n');
            }
        }
        System.out.print(out.toString());
    }
}
