class Solution {
    String transformString(String s) {
        StringBuilder sb = new StringBuilder("");

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(Character.isLowerCase(ch)) {
                sb.append((char)('z' - (ch - 'a')));
            }
            else {
                sb.append((char)('Z' - (ch - 'A')));
            }
        }

        return sb.toString();
    }
}