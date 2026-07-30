# Kattis Solutions

Java solutions to solved [Kattis](https://open.kattis.com/) competitive-programming problems, spanning dynamic programming, graph algorithms, string/keyboard parsing, and simple I/O problems.

## Contents (`JavaFiles/`)

- **Dynamic programming**: `knapsack.java`, `Knapsack2.java` (0/1 knapsack via DP table), `rodcut.java` (rod-cutting, memoized vs. plain recursive, with timing comparison), `lionbytes.java` (knapsack/rod-cutting-style profit maximization).
- **Graph**: `Graph.java` — a small graph structure used by graph-based Kattis problems.
- **String/parsing**: `wertyu.java` (shifted-keyboard decoder), `simplicity.java` (character-frequency based string simplicity score), `ovissa.java` (line-length), `ACM.java` (ACM-style scoreboard: tracks solved problems, penalty minutes, and wrong-submission counts per team).
- **Simple math/I/O**: `fifa.java`, `leggjasaman.java` (basic arithmetic on scanned input), `fizzbuzz.java` (FizzBuzz variant with extra "Bazz"/"Bezz" rules), `aboveaverage.java` (computes % of students scoring above the class average), `espresso.java` (simulated coffee-order/tank-refill counter).
- `compile.ps1` (both at repo root and inside `JavaFiles/`) — PowerShell helper that compiles any loose `.java` files and sorts sources into `JavaFiles/` and compiled classes into `ClassFiles/`. It's written against a hardcoded `F:\Katis\...` path from the author's machine, so treat it as a reference rather than a drop-in script.
- `exe.sh` — shell helper for running a compiled class.
- `ClassFiles/` — compiled `.class` output (checked in for some solutions; not required).

## Stack

Java (JDK, no external libraries).

## Setup & running

Simplest path — compile and run a single solution directly from `JavaFiles/`:

```
cd JavaFiles
javac wertyu.java
java wertyu < ../some_input.txt
```

Or compile into `ClassFiles/` explicitly:

```
javac JavaFiles/knapsack.java -d ClassFiles
java -cp ClassFiles knapsack
```

Most solutions read from stdin (as Kattis judges do), so pipe or redirect a test input file, e.g. `java wertyu < input.txt`. A few (`knapsack.java`, `lionbytes.java`, `rodcut.java`) use hardcoded sample data in `main` and can just be run directly.
