class Solution {
    public String maxOdd(String s) {
        // Scan from right to left to find the rightmost odd digit
        for (int i = s.length() - 1; i >= 0; i--) {
            int digit = s.charAt(i) - '0';
            if (digit % 2 != 0) {
                return s.substring(0, i + 1);
            }
        }

        // Return an empty string if no odd digit exists
        return "";
    }
}
