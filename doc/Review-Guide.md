# BusBuddy review guide

## Abstract

BusBuddy is a Java command-line route and timetable planner. It models boarding stops, closed road cells, passenger groups, trip windows and depot candidates with arrays and strings. Six algorithms help summarize demand, count available routes, calculate passenger loads, select compatible trips, place depots and merge operating windows. The program includes automated checks and operation-count comparisons to demonstrate correctness and efficiency.

The original abstract is in BusBuddy_Abstract.pdf. Review it against the implementation before presenting.

## Architecture

    User / reviewer
          |
        Main
          |-- automated checks and example data
          |-- BoardingCounts
          |-- GridRoutes
          |-- PassengerLoad
          |-- TripPlanner
          |-- DepotPlanner
          |-- OperatingHours
          |-- Benchmarks
          |
      Console output

Main passes arrays or strings to each module and prints the returned results. Modules are independent except OperatingHours uses TripPlanner.copyWindows to validate and copy windows. Benchmarks compares slow and efficient calculations on generated inputs. There is no database or graphical interface.

## Algorithms and correctness

1. BoardingCounts uses an array indexed by stop ID. Each boarding increments its stop count. Scanning the counts finds the largest and the number of distinct stops. Time O(n + S), space O(S). Ties select the smallest ID.
2. GridRoutes fills a table from bottom right. Each open cell has the sum of paths from its right and below, and closed cells have zero paths. The destination has one path if open. O(RC) table entries and arithmetic operations, O(RC) space. BigInteger prevents path-count overflow; arithmetic cost grows with the result size.
3. PassengerLoad adds each group at its first occupied stop and subtracts it after its last occupied stop. Prefix sums recover the load at every stop. O(n + S) time and O(S) space. End indices are inclusive.
4. TripPlanner sorts by finish time and selects each compatible window. Replacing the first trip of an optimal selection with the earliest finishing trip leaves at least as much time for the rest. O(n log n) time, O(n) copied storage. Trip windows are half-open.
5. DepotPlanner sorts candidates and binary searches the minimum gap. For a proposed gap, choosing the earliest feasible next marker leaves the most space for later depots. Feasibility decreases as the gap grows. O(n log n + n log D) time, O(n) space, where D is the coordinate range. Candidate markers must be distinct.
6. OperatingHours sorts windows by start and extends the last merged window when intervals overlap or touch. Sorting ensures no later interval can overlap an already completed window. O(n log n) time, O(n) space.

## Measurements

Main runs Benchmarks on sizes 32, 64, 128 and 256. Boarding compares scanning all boardings for each stop with counting once. Passengers compares checking every group at every stop with difference updates and prefix sums. Depots compares sequential gap trials with binary search on the same sorted markers. Counts represent inspected values or update steps, not elapsed time. Sorting and allocation are excluded from depot counts. Run the program to show the actual results.

## Five-minute review

Member 1 explains the problem, abstract, architecture, boarding counts, grid routes and passenger loads. Demonstrate the first three outputs.

Member 2 explains trip selection, depot spacing, operating hours and the benchmark results. Run Main and show a fresh example by changing the random seed in demo. Explain why modules return values to Main.

Both members should be able to explain the complete flow and answer questions about complexity.

## GitHub checklist

- Invite the second member through repository Settings > Collaborators. The teammate must accept.
- Each member should use their own GitHub account and create at least four genuine commits based on their own changes.
- Suggested work for member 1: improve boarding tests, add grid edge tests, explain passenger examples, revise architecture notes.
- Suggested work for member 2: add trip edge tests, add depot tests, improve interval validation tests, revise run instructions.
- Run git shortlog -sn --all to check author counts. Push your own commits and verify them on GitHub.
- The instructor also requests class files in bin. Compile before review. If you choose to include them in GitHub, add the generated class files explicitly.

## Verified sample run

The automated runner passed 19 checks. On the course examples it returned busiest stop 5 with 3 boardings and 4 distinct stops, 3 grid paths, passenger loads [12, 20, 20, 23, 23, 15], 3 trips, depot gap 15 and operating windows [[6, 13], [14, 21]].

| Input size | Boarding slow / fast | Passenger slow / fast | Depot slow / fast |
| --- | --- | --- | --- |
| 32 | 1024 / 64 | 1024 / 64 | 753 / 159 |
| 64 | 4096 / 128 | 4096 / 128 | 3041 / 383 |
| 128 | 16384 / 256 | 16384 / 256 | 12225 / 895 |
| 256 | 65536 / 512 | 65536 / 512 | 49025 / 2047 |

The boarding and passenger slow methods perform quadratic work when both input dimensions grow together. The efficient methods grow linearly in these experiments. Binary search reduces the number of gap trials compared with checking every integer gap.

## Possible extensions

Add a next-departure lookup using a lower bound on sorted departure times, and allow users to load route data from a file.

## Walkthrough for the architecture review

### Passenger load example

1. Main calls PassengerLoad.calculate with 6 stops and groups [0,2,12], [1,4,8] and [3,5,15].
2. PassengerLoad validates each group, adds its passenger count at the first stop and subtracts it immediately after the last occupied stop.
3. A running sum converts the difference array into [12,20,20,23,23,15].
4. PassengerLoad returns the array to Main, which prints it and checks it against the expected result during tests.

### Module relationships

Main controls the demonstration and calls each planning module directly. The planning modules return values without reading from the console. OperatingHours calls TripPlanner.copyWindows to validate and copy interval inputs before sorting them. This protects the original input from modification.

    Main -> BoardingCounts -> count summary
    Main -> GridRoutes -> path count
    Main -> PassengerLoad -> load array
    Main -> TripPlanner -> trip count
    Main -> DepotPlanner -> minimum gap
    Main -> OperatingHours -> TripPlanner.copyWindows -> merged windows
    Main -> Benchmarks -> operation counts

For the demo, change the boarding seed in Main.demo, run the program again and explain why the boarding results can change while the fixed examples remain the same.
