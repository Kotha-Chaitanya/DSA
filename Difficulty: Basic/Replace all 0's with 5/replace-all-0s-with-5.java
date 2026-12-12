class Solution {
    public int convertFive(int n) {
       String s=Integer.toString(n);
       StringBuilder sb=new StringBuilder(s);
       for(int i=0;i<sb.length();i++)
       {
           if(sb.charAt(i)=='0')
           {
               sb.setCharAt(i,'5');
           }
       }
       String k=sb.toString();
       int x=Integer.parseInt(k);
       return x;
       
        
    }
}