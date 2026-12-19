package uva;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
public class uva10810 {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static long inversions;
    static int[] temp;

    static String nextToken() throws Exception {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                inversions += (mid - i + 1);
            }
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        for (int idx = left; idx <= right; idx++) {
            arr[idx] = temp[idx];
        }
    }

    public static void main(String[] args) throws Exception {
        StringBuilder out = new StringBuilder();
        while (true) {
            String tok = nextToken();
            if (tok == null) break;
            int n = Integer.parseInt(tok);
            if (n == 0) break;

            int[] arr = new int[n];
            temp = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(nextToken());
            }

            inversions = 0;
            mergeSort(arr, 0, n - 1);
            out.append(inversions).append("\n");
        }
        System.out.print(out.toString());
    }
}
