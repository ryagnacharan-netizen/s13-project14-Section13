// Project entry point - Tests and demonstrations for CO1 through CO6
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;

public final class Main {
    private static int tests;
    private static void check(boolean condition, String name) {
        if (!condition) throw new AssertionError(name);
        tests++;
    }
    private static void tests() {
        check(Arrays.equals(BoardingCounts.busiest(new int[]{5,2,5,9,2,5,1}, 10), new int[]{5,3,4}), "boarding example");
        check(Arrays.equals(BoardingCounts.busiest(new int[0], 0), new int[]{-1,0,0}), "empty boarding");
        check(Arrays.equals(BoardingCounts.busiest(new int[]{2,1}, 3), new int[]{1,1,2}), "tie");
        check(Arrays.equals(BoardingCounts.busiest(new int[]{4,4,4}, 6), new int[]{4,3,1}), "same stop repeated");
        check(Arrays.equals(BoardingCounts.busiest(new int[]{0}, 1), new int[]{0,1,1}), "single stop");
        check(Arrays.equals(BoardingCounts.busiest(new int[]{3,3,1,1}, 5), new int[]{1,2,2}), "tied counts choose lowest ID");
        check(Arrays.equals(BoardingCounts.busiest(new int[0], 5), new int[]{-1,0,0}), "unused stops");
        boolean negativeRejected = false;
        try { BoardingCounts.busiest(new int[]{-1}, 2); } catch (IllegalArgumentException e) { negativeRejected = true; }
        check(negativeRejected, "negative stop ID");
        boolean countRejected = false;
        try { BoardingCounts.busiest(new int[0], -1); } catch (IllegalArgumentException e) { countRejected = true; }
        check(countRejected, "negative stop count");
        check(GridRoutes.count(new String[]{"....",".#..","...#","#..."}).equals(BigInteger.valueOf(3)), "grid example");
        check(GridRoutes.count(new String[]{"#"}).equals(BigInteger.ZERO), "blocked grid");
        check(GridRoutes.count(new String[]{"."}).equals(BigInteger.ONE), "single grid");
        check(GridRoutes.count(new String[0]).equals(BigInteger.ZERO), "empty grid");
        check(GridRoutes.count(new String[]{"..",".."}).equals(BigInteger.valueOf(2)), "two grid paths");
        check(GridRoutes.count(new String[]{"#.",".."}).equals(BigInteger.ZERO), "blocked start");
        check(GridRoutes.count(new String[]{"..",".#"}).equals(BigInteger.ZERO), "blocked destination");
        check(GridRoutes.count(new String[]{"...."}).equals(BigInteger.ONE), "single row");
        check(GridRoutes.count(new String[]{".",".","."}).equals(BigInteger.ONE), "single column");
        boolean raggedRejected = false;
        try { GridRoutes.count(new String[]{"..","."}); } catch (IllegalArgumentException e) { raggedRejected = true; }
        check(raggedRejected, "ragged grid");
        boolean nullRowRejected = false;
        try { GridRoutes.count(new String[]{null}); } catch (IllegalArgumentException e) { nullRowRejected = true; }
        check(nullRowRejected, "null grid row");
        check(Arrays.equals(PassengerLoad.calculate(6, new int[][]{{0,2,12},{1,4,8},{3,5,15}}), new long[]{12,20,20,23,23,15}), "passenger example");
        check(Arrays.equals(PassengerLoad.calculate(3, new int[0][]), new long[3]), "empty groups");
        check(PassengerLoad.calculate(1, new int[][]{{0,0,Integer.MAX_VALUE},{0,0,Integer.MAX_VALUE}})[0] == 4294967294L, "large load");
        check(Arrays.equals(PassengerLoad.calculate(0, new int[0][]), new long[0]), "zero stops");
        check(Arrays.equals(PassengerLoad.calculate(3, new int[][]{{1,1,7}}), new long[]{0,7,0}), "single stop group");
        check(Arrays.equals(PassengerLoad.calculate(4, new int[][]{{0,1,4},{2,3,6}}), new long[]{4,4,6,6}), "adjacent groups");
        check(Arrays.equals(PassengerLoad.calculate(3, new int[][]{{0,2,2},{0,2,3}}), new long[]{5,5,5}), "overlapping groups");
        check(Arrays.equals(PassengerLoad.calculate(2, new int[][]{{0,1,0}}), new long[]{0,0}), "zero passengers");
        boolean rangeRejected = false;
        try { PassengerLoad.calculate(2, new int[][]{{0,2,1}}); } catch (IllegalArgumentException e) { rangeRejected = true; }
        check(rangeRejected, "out of range group");
        boolean negativeLoadRejected = false;
        try { PassengerLoad.calculate(2, new int[][]{{0,1,-1}}); } catch (IllegalArgumentException e) { negativeLoadRejected = true; }
        check(negativeLoadRejected, "negative passengers");
        check(TripPlanner.maximumTrips(new int[][]{{0,40},{30,70},{45,90},{95,130},{70,100}}) == 3, "trip example");
        check(TripPlanner.maximumTrips(new int[][]{{0,1},{1,2}}) == 2, "touching trips");
        check(TripPlanner.maximumTrips(new int[0][]) == 0, "empty trips");
        check(DepotPlanner.spacing(new int[]{0,4,9,15,22,30}, 3) == 15, "depot example");
        check(DepotPlanner.spacing(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE}, 2) == 4294967295L, "large gap");
        check(Arrays.deepEquals(OperatingHours.merge(new int[][]{{6,10},{9,12},{14,18},{17,21},{12,13}}), new int[][]{{6,13},{14,21}}), "hours example");
        check(OperatingHours.merge(new int[0][]).length == 0, "empty hours");
        check(Arrays.deepEquals(OperatingHours.merge(new int[][]{{1,2},{1,2}}), new int[][]{{1,2}}), "duplicate windows");
        boolean rejected = false;
        try { BoardingCounts.busiest(new int[]{3}, 3); } catch (IllegalArgumentException e) { rejected = true; }
        check(rejected, "invalid stop");
    }
    private static void demo() {
        Random random = new Random(42);
        int[] stops = new int[12];
        for (int i = 0; i < stops.length; i++) stops[i] = random.nextInt(6);
        System.out.println("Boardings " + Arrays.toString(stops));
        System.out.println("Busiest [stop,count,distinct] " + Arrays.toString(BoardingCounts.busiest(stops, 6)));
        System.out.println("Grid routes " + GridRoutes.count(new String[]{"....",".#..","...#","#..."}));
        System.out.println("Passengers " + Arrays.toString(PassengerLoad.calculate(6, new int[][]{{0,2,12},{1,4,8},{3,5,15}})));
        System.out.println("Maximum trips " + TripPlanner.maximumTrips(new int[][]{{0,40},{30,70},{45,90},{95,130},{70,100}}));
        System.out.println("Depot spacing " + DepotPlanner.spacing(new int[]{0,4,9,15,22,30}, 3));
        System.out.println("Operating hours " + Arrays.deepToString(OperatingHours.merge(new int[][]{{6,10},{9,12},{14,18},{17,21},{12,13}})));
    }
    public static void main(String[] args) {
        tests();
        System.out.println("Passed " + tests + " tests.");
        demo();
        Benchmarks.run();
    }
}
