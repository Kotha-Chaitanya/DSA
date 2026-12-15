class Solution {
    public int lastWordLen(String s) {
        // code here
        s=s.trim();
        int c=0;
        for(int i=s.length()-1;i>=0;i--)
        {
            if(s.charAt(i)!=' ') 
            {
                c++;
            }
            else
            {
                break;
            }
        }
        return c;
    }
}