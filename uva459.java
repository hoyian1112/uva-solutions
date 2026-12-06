package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
public class uva459 {
static int[] parent;
static int components;

static int find(int x) {
    if (parent[x] == x) return x;
    parent[x] = find(parent[x]);
    return parent[x];
}

static void union(int a, int b) {
    int ra = find(a);
    int rb = find(b);
    if (ra != rb) {
        parent[rb] = ra;
        components--;
    }
}

public static void main(String[] args) throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    String firstLine = br.readLine();
    if (firstLine == null) return;

    int cases = Integer.parseInt(firstLine.trim());
    String line;

    // 跳過第一筆測資前的空白行
    while ((line = br.readLine()) != null && line.trim().isEmpty()) {
        // 等待第一個有效字元
    }

    StringBuilder out = new StringBuilder();
    int processed = 0;

    while (processed < cases && line != null) {
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            line = br.readLine();
            continue;
        }

        char maxNode = trimmed.charAt(0);
        int n = maxNode - 'A' + 1;
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        components = n;

        while ((line = br.readLine()) != null) {
            String edge = line.trim();
            if (edge.isEmpty()) {
                break; // 空行代表本筆測資結束
            }
            if (edge.length() >= 2) {
                int u = edge.charAt(0) - 'A';
                int v = edge.charAt(1) - 'A';
                union(u, v);
            }
        }

        if (processed > 0) {
            out.append("\n");
        }
        out.append(components).append("\n");
        processed++;
    }

    System.out.print(out.toString());
}
}