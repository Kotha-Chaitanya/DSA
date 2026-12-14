class Solution {
    public String customSortString(String order, String s) {
        int a[]=new int[26];
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            a[s.charAt(i)-'a']++;
        }
        for(int i=0;i<order.length();i++)
        {
            int idx=order.charAt(i)-'a';
            while(a[idx]>0)
            {
                ans.append(order.charAt(i));
                a[idx]--;
            }
        }
        for(int i=0;i<a.length;i++)
        {
            while(a[i]>0)
            {
                ans.append((char)(i+'a'));
                a[i]--;
            }
        }
        return new String(ans);
    }
}