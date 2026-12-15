class Solution {
    public String printString(String s, char ch, int count) {
        int occ = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ch) {
                occ++;
            }

            // Once the character has appeared 'count' times, return the rest of the string
            if (occ == count) {
                return s.substring(i + 1);
            }
        }

        // Return an empty string if the character doesn't appear 'count' times
        return "";
    }
}
