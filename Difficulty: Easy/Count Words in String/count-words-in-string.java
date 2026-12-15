class Solution {
    public int countWords(String s) {
        int count = 0;
        boolean inWord = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // Check if current character is a separator (space, newline, or tab)
            if (c == ' ' || c == '\n' || c == '\t') {
                inWord = false;
            } else if (!inWord) {
                // Transitioning from a separator into a new word
                count++;
                inWord = true;
            }
        }

        return count;
    }
}
