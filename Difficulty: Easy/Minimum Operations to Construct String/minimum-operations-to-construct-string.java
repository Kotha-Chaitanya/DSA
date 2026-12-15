class Solution {
    public int minOperations(String s) {
        int n = s.length();

        // Check from the largest possible duplicated prefix down to length 1
        for (int p = n / 2; p >= 1; p--) {
            boolean valid = true;
            for (int j = 0; j < p; j++) {
                if (s.charAt(j) != s.charAt(p + j)) {
                    valid = false;
                    break;
                }
            }
            // Duplicating a prefix of length p saves (p - 1) operations
            if (valid) {
                return n - p + 1;
            }
        }

        // If no prefix is duplicated, type every character one by one
        return n;
    }
}
