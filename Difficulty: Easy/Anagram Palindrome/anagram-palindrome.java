class Solution {
    boolean canFormPalindrome(String s) {
        int[] freq = new int[26];

        // Count frequency of each lowercase English letter
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Count how many characters have an odd frequency
        int oddCount = 0;
        for (int count : freq) {
            if (count % 2 != 0) {
                oddCount++;
            }
        }

        // A palindrome can have at most one character with an odd frequency
        return oddCount <= 1;
    }
}
