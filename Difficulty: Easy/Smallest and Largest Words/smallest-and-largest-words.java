import java.util.ArrayList;

class Solution {
    public ArrayList<String> smallerAndLarge(String s) {
        String[] words = s.trim().split("\\s+");

        String smaller = "";
        String large = "";
        int minLength = Integer.MAX_VALUE;
        int maxLength = 0;

        for (String word : words) {
            if (word.isEmpty()) continue;

            int len = word.length();

            // Strictly smaller (<) keeps the FIRST occurring shortest word
            if (len < minLength) {
                minLength = len;
                smaller = word;
            }

            // Greater or equal (>=) keeps the LAST occurring longest word
            if (len >= maxLength) {
                maxLength = len;
                large = word;
            }
        }

        ArrayList<String> result = new ArrayList<>();
        result.add(smaller);
        result.add(large);
        return result;
    }
}
