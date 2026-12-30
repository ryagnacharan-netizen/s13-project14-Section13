// CO5 - Sorting and interval merging; CO6 - ArrayList usage
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public final class OperatingHours {
    private OperatingHours() {}

    public static int[][] merge(int[][] windows) {
        int[][] sorted = TripPlanner.copyWindows(windows);
        Arrays.sort(sorted, Comparator.comparingInt(w -> w[0]));
        List<int[]> result = new ArrayList<>();
        for (int[] w : sorted) {
            if (result.isEmpty() || w[0] > result.get(result.size() - 1)[1]) result.add(w);
            else {
                int[] last = result.get(result.size() - 1);
                last[1] = Math.max(last[1], w[1]);
            }
        }
        return result.toArray(new int[0][]);
    }
}
