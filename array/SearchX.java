public class SearchX {
    public static void main(String[] args) {
        System.out.println(solve(5, 3, new int[]{1, 2, 3, 4, 5}));
    }

    public static String solve(int N, int X, int[] A) {
        for (int i = 0; i < N; i++) {
            if (A[i] == X) {
                return "YES";
            }
        }
        return "NO";
    }
}