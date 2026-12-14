class Solution {
    String removeDuplicates(String s) {
        String res="";
        for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
          if(res.indexOf(ch)==-1) {
                res=res+ch;
            }
        }
        return res;
    }
}