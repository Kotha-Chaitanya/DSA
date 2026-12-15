class Solution {
    long countStr(int n) {
        long N = n;

        // 1. All 'a's: 1
        // 2. One 'b', rest 'a's: n
        // 3. One 'c', rest 'a's: n
        // 4. One 'b' and one 'c', rest 'a's: n * (n - 1)
        // 5. Two 'c's, rest 'a's: n * (n - 1) / 2
        // 6. One 'b' and two 'c's, rest 'a's: n * (n - 1) * (n - 2) / 2

        return 1 + (2 * N) + (N * (N - 1)) + (N * (N - 1) / 2) + (N * (N - 1) * (N - 2) / 2);
    }
}
