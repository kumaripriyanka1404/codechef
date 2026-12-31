# CodeChef Solutions

This repository contains Java solutions to programming problems. Each solution is kept in its own source file.

## Available solution

| File | Description |
| --- | --- |
| [`array/SearchX.java`](array/SearchX.java) | Checks whether the value `X` appears in the first `N` elements of an integer array. |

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
