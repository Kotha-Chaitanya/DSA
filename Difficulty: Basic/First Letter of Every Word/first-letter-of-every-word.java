class Solution {
    String firstAlphabet(String s) {
       String t="";
       String a[]=s.split(" ");
       for(int i=0;i<a.length;i++)
       {
           String k=a[i];
           t=t+k.charAt(0);
       }
       return t; 
    }
};