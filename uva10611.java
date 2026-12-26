package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
public class uva10611 {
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

	    static int findSmaller(int[] a, int q) {
	        int l = 0, r = a.length - 1, ans = -1;
	        while (l <= r) {
	            int mid = l + (r - l) / 2;
	            if (a[mid] < q) {
	                ans = a[mid];
	                l = mid + 1;
	            } else {
	                r = mid - 1;
	            }
	        }
	        return ans;
	    }

	    static int findLarger(int[] a, int q) {
	        int l = 0, r = a.length - 1, ans = -1;
	        while (l <= r) {
	            int mid = l + (r - l) / 2;
	            if (a[mid] > q) {
	                ans = a[mid];
	                r = mid - 1;
	            } else {
	                l = mid + 1;
	            }
	        }
	        return ans;
	    }

	    public static void main(String[] args) throws Exception {
	        String nTok = nextToken();
	        if (nTok == null) return;
	        int n = Integer.parseInt(nTok);
	        int[] a = new int[n];
	        for (int i = 0; i < n; i++) a[i] = Integer.parseInt(nextToken());

	        int qCount = Integer.parseInt(nextToken());
	        StringBuilder out = new StringBuilder();
	        for (int i = 0; i < qCount; i++) {
	            int q = Integer.parseInt(nextToken());
	            int s = findSmaller(a, q);
	            int h = findLarger(a, q);
	            out.append(s == -1 ? "X" : s).append(" ").append(h == -1 ? "X" : h).append("\n");
	        }
	        System.out.print(out.toString());
	    }
	}
