// CO3 - Difference arrays and prefix sums; CO6 - Array usage
public final class PassengerLoad {
    private PassengerLoad() {}

    // Each group is [first stop, last occupied stop inclusive, passengers].
    public static long[] calculate(int stops, int[][] groups) {
        if (stops < 0) throw new IllegalArgumentException("Negative stops");
        long[] diff = new long[stops + 1];
        for (int[] g : groups) {
            if (g.length != 3 || g[0] < 0 || g[1] < g[0] || g[1] >= stops || g[2] < 0)
                throw new IllegalArgumentException("Invalid group");
            diff[g[0]] += g[2];
            diff[g[1] + 1] -= g[2];
        }
        long[] load = new long[stops];
        long current = 0;
        for (int i = 0; i < stops; i++) { current += diff[i]; load[i] = current; }
        return load;
    }
}
