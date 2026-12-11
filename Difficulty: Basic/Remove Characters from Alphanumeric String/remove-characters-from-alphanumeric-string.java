class Solution {
    String removeCharacters(String s) {
        String t="";
        for(int i=0;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                t=t+s.charAt(i);
            }
        }
        return t;
    }
}