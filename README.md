# CodeChef Solutions

This repository contains Java solutions to programming problems. Each solution is kept in its own source file.

## Available solution

| File | Description |
| --- | --- |
| [`array/SearchX.java`](array/SearchX.java) | Checks whether the value `X` appears in the first `N` elements of an integer array. |

### SearchX

`solve` scans the array from the first element through index `N - 1`. It returns `"YES"` when it finds `X`, and `"NO"` if the scan completes without finding it. The implementation takes **O(N)** time and **O(1)** extra space.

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
