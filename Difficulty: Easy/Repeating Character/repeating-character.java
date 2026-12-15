class Solution {
    static int repeatedCharacter(String S) {
        boolean[] visited = new boolean[256];
        int res = -1;

        // Traverse from right to left to track the leftmost repeating index
        for (int i = S.length() - 1; i >= 0; i--) {
            char ch = S.charAt(i);
            if (visited[ch]) {
                res = i;
            } else {
                visited[ch] = true;
            }
        }

        return res;
    }
}
