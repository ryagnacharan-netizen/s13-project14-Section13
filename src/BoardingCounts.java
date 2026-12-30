// CO3 - Arrays and frequency counting
import java.util.Arrays;

public final class BoardingCounts {
    private BoardingCounts() {}

    // Stop IDs are integers in [0, stopCount). Ties go to the smallest ID.
    public static int[] busiest(int[] stops, int stopCount) {
        if (stopCount < 0) throw new IllegalArgumentException("Negative stop count");
        int[] counts = new int[stopCount];
        for (int stop : stops) {
            if (stop < 0 || stop >= stopCount) throw new IllegalArgumentException("Invalid stop");
            counts[stop]++;
        }
        if (stops.length == 0) return new int[]{-1, 0, 0};
        int best = 0, distinct = 0;
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) distinct++;
            if (counts[i] > counts[best]) best = i;
        }
        return new int[]{best, counts[best], distinct};
    }

    public static int[] brute(int[] stops, int stopCount) {
        int[] counts = new int[stopCount];
        for (int stop : stops) counts[stop]++;
        int[] result = {-1, 0, 0};
        for (int i = 0; i < stopCount; i++) {
            if (counts[i] > 0) result[2]++;
            if (counts[i] > result[1]) { result[0] = i; result[1] = counts[i]; }
        }
        return result;
    }

    public static long[] measured(int[] stops, int stopCount, boolean slow) {
        long operations = 0;
        int best = -1, max = 0;
        if (slow) {
            for (int stop = 0; stop < stopCount; stop++) {
                int count = 0;
                for (int value : stops) { operations++; if (value == stop) count++; }
                if (count > max) { max = count; best = stop; }
            }
        } else {
            int[] counts = new int[stopCount];
            for (int value : stops) { operations++; counts[value]++; }
            for (int i = 0; i < stopCount; i++) {
                operations++;
                if (counts[i] > max) { max = counts[i]; best = i; }
            }
        }
        return new long[]{best, max, operations};
    }
}
