// CO5 - Sorting and greedy trip selection
import java.util.Arrays;
import java.util.Comparator;

public final class TripPlanner {
    private TripPlanner() {}

    // Select the maximum number of non-overlapping half-open trip windows.
    public static int maximumTrips(int[][] windows) {
        int[][] sorted = copyWindows(windows);
        Arrays.sort(sorted, Comparator.comparingInt((int[] w) -> w[1]).thenComparingInt(w -> w[0]));
        int count = 0, end = 0;
        for (int[] w : sorted) {
            if (count == 0 || w[0] >= end) { count++; end = w[1]; }
        }
        return count;
    }

    static int[][] copyWindows(int[][] windows) {
        int[][] copy = new int[windows.length][];
        for (int i = 0; i < windows.length; i++) {
            if (windows[i].length != 2 || windows[i][0] >= windows[i][1])
                throw new IllegalArgumentException("Invalid window");
            copy[i] = windows[i].clone();
        }
        return copy;
    }
}
