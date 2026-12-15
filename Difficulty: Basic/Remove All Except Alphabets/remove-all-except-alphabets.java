class Solution {
    public String removeChars(String s) {
        // code here
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<s.length();i++)
        {
            if(Character.isLetter(s.charAt(i)))
            {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
};