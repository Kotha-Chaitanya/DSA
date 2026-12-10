class Solution {
    public String longestPalindrome(String s) {
        
        int start = 0;
        int max = 0;
        
        for (int i = 0; i < s.length(); i++) {
            int even = expand(s, i, i + 1);
            int odd = expand(s, i, i);
            int curmax = Math.max(even, odd);
            
            if (curmax > max) {
                max = curmax;
                start = i - (curmax - 1) / 2; // substring start position
            }
        }
        return s.substring(start, start + max);
    }

    int expand(String s, int i, int j) {
        while (i >= 0 && j < s.length() && s.charAt(i) == s.charAt(j)) {
            i--;
            j++;
        }
        return j - i - 1;
    }
}
