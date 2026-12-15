class Solution {
    boolean divisibleBy4(String s) {
        int n;

        if(s.length() >= 2) {
            StringBuilder sb = new StringBuilder();

            sb.append(s.charAt(s.length()-2));
            sb.append(s.charAt(s.length()-1));

            n = Integer.parseInt(sb.toString());
        }
        else {
            n = Integer.parseInt(s);
        }

        return n % 4 == 0;
    }
}