// CO2 - Dynamic programming for grid paths
import java.math.BigInteger;

public final class GridRoutes {
    private GridRoutes() {}

    // Count paths moving only right or down. Null or empty grids have no paths.
    public static BigInteger count(String[] grid) {
        if (grid == null || grid.length == 0) return BigInteger.ZERO;
        if (grid[0] == null) throw new IllegalArgumentException("Null row");
        int cols = grid[0].length();
        for (String row : grid) {
            if (row == null || row.length() != cols) throw new IllegalArgumentException("Ragged grid");
            for (int c = 0; c < cols; c++)
                if (row.charAt(c) != '.' && row.charAt(c) != '#') throw new IllegalArgumentException("Invalid cell");
        }
        if (cols == 0) return BigInteger.ZERO;
        BigInteger[][] memo = new BigInteger[grid.length][cols];
        // Fill the memo table bottom-up to avoid recursion depth limits.
        for (int r = grid.length - 1; r >= 0; r--) {
            for (int c = cols - 1; c >= 0; c--) {
                if (grid[r].charAt(c) == '#') memo[r][c] = BigInteger.ZERO;
                else if (r == grid.length - 1 && c == cols - 1) memo[r][c] = BigInteger.ONE;
                else memo[r][c] = (r + 1 < grid.length ? memo[r + 1][c] : BigInteger.ZERO)
                        .add(c + 1 < cols ? memo[r][c + 1] : BigInteger.ZERO);
            }
        }
        return memo[0][0];
    }
}
