class Solution {
    public int minValueToBalance(List<Integer> arr) {
       int n=arr.size();
       int l1=n/2;
       int s1=0;
       int s2=0;
       for(int i=0;i<l1;i++)
       {
           s1=s1+arr.get(i);
       }
       for(int i=l1;i<n;i++)
       {
           s2=s2+arr.get(i);
       }
     if(s2>s1)
     return s2-s1;
     return s1-s2;
    }
};