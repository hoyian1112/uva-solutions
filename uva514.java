package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;
public class uva514 {
	public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;
        StringBuilder sb = new StringBuilder();
        StringTokenizer st = null;

        while (true) {
            int n = nextInt(br);
            if (n == -1 || n == 0) break;

            while (true) {
                int first = nextInt(br);
                if (first == -1) return;
                if (first == 0) {
                    sb.append("\n");
                    break;
                }

                int[] target = new int[n];
                target[0] = first;
                for (int i = 1; i < n; i++) {
                    target[i] = nextInt(br);
                }

                sb.append(canReorder(n, target) ? "Yes\n" : "No\n");
            }
        }
        System.out.print(sb.toString());
    }

    private static boolean canReorder(int n, int[] target) {
        Deque<Integer> stack = new ArrayDeque<>();
        int nextIncoming = 1;

        for (int desired : target) {
            while (nextIncoming <= n && (stack.isEmpty() || stack.peek() != desired)) {
                stack.push(nextIncoming++);
            }
            if (!stack.isEmpty() && stack.peek() == desired) {
                stack.pop();
            } else {
                return false;
            }
        }
        return true;
    }

    private static int nextInt(BufferedReader br) throws Exception {
        while (true) {
            String s = br.readLine();
            if (s == null) return -1;
            StringTokenizer st = new StringTokenizer(s);
            if (st.hasMoreTokens()) {
                return Integer.parseInt(st.nextToken());
            }
        }
    }
}