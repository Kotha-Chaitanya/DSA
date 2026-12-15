class Solution {
    public String printNumber(String s) {
        // code here
        String st="";
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='a'||c=='b'||c=='c')
            {
                st=st+"2";
            }
            else if(c=='d'||c=='e'||c=='f')
            {
                st=st+"3";
            }
            else if(c=='g'||c=='h'||c=='i')
            {
                st=st+"4";
            }
             else if(c=='j'||c=='k'||c=='l')
            {
                st=st+"5";
            }
             else if(c=='m'||c=='n'||c=='o')
            {
                st=st+"6";
            }
             else if(c=='p'||c=='q'||c=='r'||c=='s')
            {
                st=st+"7";
            }
             else if(c=='t'||c=='u'||c=='v')
            {
                st=st+"8";
            }
            else
            {
                st=st+"9";
            }


        }
        return st;
    }
}