// CO1 - Algorithm analysis, Big-O and operation counting
import java.util.Arrays;
import java.util.Random;

public final class Benchmarks {
    private Benchmarks() {}
    private static long[] passengerSlow(int stops, int[][] groups) {
        long[] result = new long[stops];
        long ops = 0;
        for (int s = 0; s < stops; s++) {
            for (int[] g : groups) {
                ops++;
                if (g[0] <= s && s <= g[1]) result[s] += g[2];
            }
        }
        return new long[]{Arrays.hashCode(result), ops};
    }
    private static long[] passengerFast(int stops, int[][] groups) {
        long[] diff = new long[stops + 1], result = new long[stops];
        long ops = 0, current = 0;
        for (int[] g : groups) { diff[g[0]] += g[2]; diff[g[1]+1] -= g[2]; ops++; }
        for (int s = 0; s < stops; s++) { current += diff[s]; result[s] = current; ops++; }
        return new long[]{Arrays.hashCode(result), ops};
    }
    private static long[] depotMeasure(int[] a, int k, boolean slow) {
        long ops = 0, answer = 0, low = 0, high = ((long)a[a.length-1] - a[0]) / (k-1);
        long candidate = slow ? 0 : -1;
        while (slow ? candidate <= high : low <= high) {
            long gap = slow ? candidate : low + (high-low)/2;
            int placed = 1;
            long last = a[0];
            for (int i = 1; i < a.length && placed < k; i++) {
                ops++;
                if ((long)a[i] - last >= gap) { placed++; last = a[i]; }
            }
            if (slow) {
                if (placed >= k) answer = gap;
                else break;
                candidate++;
            } else {
                if (placed >= k) { answer = gap; low = gap + 1; }
                else high = gap - 1;
            }
        }
        return new long[]{answer, ops};
    }
    public static void run() {
        System.out.println("Operation counts (slow / efficient):");
        for (int n : new int[]{32,64,128,256}) {
            Random random = new Random(42);
            int[] stops = new int[n], markers = new int[n];
            int[][] groups = new int[n][3];
            for (int i = 0; i < n; i++) {
                stops[i] = random.nextInt(n);
                markers[i] = i * 3;
                int start = random.nextInt(n);
                groups[i] = new int[]{start, start + random.nextInt(n-start), 1 + random.nextInt(20)};
            }
            long[] b1 = BoardingCounts.measured(stops,n,true), b2 = BoardingCounts.measured(stops,n,false);
            long[] p1 = passengerSlow(n,groups), p2 = passengerFast(n,groups);
            long[] d1 = depotMeasure(markers,3,true), d2 = depotMeasure(markers,3,false);
            if (b1[0] != b2[0] || b1[1] != b2[1] || p1[0] != p2[0] || d1[0] != d2[0])
                throw new AssertionError("Benchmark mismatch");
            System.out.printf("n=%d boarding=%d/%d passengers=%d/%d depots=%d/%d%n",
                n,b1[2],b2[2],p1[1],p2[1],d1[1],d2[1]);
        }
    }
}
