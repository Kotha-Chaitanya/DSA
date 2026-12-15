import java.util.HashMap;
import java.util.Map;

class Solution {
    public static boolean makePalindrome(String[] arr) {
        Map<String, Integer> freq = new HashMap<>();

        // Count the frequency of every string in the array
        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        int oddPalindromes = 0;

        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            String s = entry.getKey();
            int count = entry.getValue();
            String rev = new StringBuilder(s).reverse().toString();

            if (!s.equals(rev)) {
                // Non-palindromic strings must pair up with their exact reverse
                if (freq.getOrDefault(rev, 0) != count) {
                    return false;
                }
            } else {
                // Palindromic strings can pair up, leaving at most one odd string for the center
                if (count % 2 != 0) {
                    oddPalindromes++;
                }
            }
        }

        return oddPalindromes <= 1;
    }
}
