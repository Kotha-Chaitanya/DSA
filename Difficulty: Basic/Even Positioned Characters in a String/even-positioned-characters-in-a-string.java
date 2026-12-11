class Solution {
    public String getEvenCharacters(String s) {
        String t="";
       for(int i=0;i<s.length();i++)
       {
           if(i%2==0)
           {
               t=t+s.charAt(i);
           }
       }
       return t; 
    }
}