# CodeChef Solutions

This repository contains Java solutions to programming problems. Each solution is kept in its own source file.

## Available solutions

| File | Description |
| --- | --- |
| [`array/SearchX.java`](array/SearchX.java) | Checks whether the value `X` appears in the first `N` elements of an integer array. |
| [`array/MaximumInArray.java`](array/MaximumInArray.java) | Reads multiple arrays and prints the maximum value for each one. |

### SearchX

`solve(int N, int X, int[] A)` takes the number of entries to inspect (`N`), the target value (`X`), and the integer array (`A`). It scans indices `0` through `N - 1`, returning `"YES"` when it finds `X` and `"NO"` otherwise. The implementation takes **O(N)** time and **O(1)** extra space.

The current `main` method runs a hard-coded example; it does not read input from standard input.

To compile and run the example from the repository root:

```sh
javac array/SearchX.java
java -cp array SearchX
```

Expected output:

```text
YES
```

### MaximumInArray

This program reads a test-case count from standard input. For each case, it reads the number of values followed by those values, then prints the maximum. The current implementation initializes the maximum to `0`, so an array containing only negative values produces `0`. It takes **O(N)** time and **O(N)** extra space per case, where `N` is the number of values.

To compile and run it from the repository root:

```sh
javac array/MaximumInArray.java
java -cp array MaximumInArray
```

Example input:

```text
2
4
3 6 1 4
3
2 7 5
```

Expected output:

```text
6
7
```
