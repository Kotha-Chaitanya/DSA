class Solution {
    public String convert(String s) {
        StringBuilder sb = new StringBuilder(s);
        sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));
        for(int i = 1; i < sb.length(); i++)
        {
            if(sb.charAt(i-1) == ' ')
            {
                sb.setCharAt(i, Character.toUpperCase(sb.charAt(i)));
            }
        }
        return sb.toString();
    }
}