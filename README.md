# BusBuddy: Route and Timetable Planner

A Java 11 command-line DSA project for public transport planning. The program runs six planning examples, automated checks and operation-count comparisons.

## Run in VS Code

Open this folder in VS Code. Install a JDK 11 or newer if javac is unavailable. In the terminal, from this folder, run

    javac --release 11 -d bin src/*.java
    java -cp bin Main

On PowerShell if wildcard expansion fails, use

    javac --release 11 -d bin (Get-ChildItem src/*.java | ForEach-Object FullName)

## Layout

- src/ contains all Java source files.
- bin/ contains generated class files after compilation.
- doc/ contains the existing abstract and the architecture and review notes.
- Main runs tests and demonstrations.
- Benchmarks compares counted operations on growing inputs.

## Modules

| Class | Responsibility |
| --- | --- |
| BoardingCounts | Count boardings and identify the busiest stop |
| GridRoutes | Count right/down paths around closed cells |
| PassengerLoad | Calculate onboard passengers at each stop |
| TripPlanner | Select the maximum number of non-overlapping trips |
| DepotPlanner | Maximize minimum spacing between depots |
| OperatingHours | Merge overlapping or touching service windows |

See doc/Review-Guide.md for architecture, algorithms and presentation roles.
