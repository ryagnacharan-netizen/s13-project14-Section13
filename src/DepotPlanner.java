// CO4 - Binary search on the answer
import java.util.Arrays;

public final class DepotPlanner {
    private DepotPlanner() {}

    // Maximize the minimum distance between k distinct candidate locations.
    public static long spacing(int[] markers, int k) {
        if (k < 2 || k > markers.length) throw new IllegalArgumentException("Invalid depot count");
        int[] a = markers.clone();
        Arrays.sort(a);
        for (int i = 1; i < a.length; i++)
            if (a[i] == a[i - 1]) throw new IllegalArgumentException("Duplicate marker");
        long low = 0, high = ((long) a[a.length - 1] - a[0]) / (k - 1);
        while (low < high) {
            long mid = low + (high - low + 1) / 2;
            int placed = 1;
            long last = a[0];
            for (int i = 1; i < a.length && placed < k; i++) {
                if ((long) a[i] - last >= mid) { placed++; last = a[i]; }
            }
            if (placed >= k) low = mid;
            else high = mid - 1;
        }
        return low;
    }
}
