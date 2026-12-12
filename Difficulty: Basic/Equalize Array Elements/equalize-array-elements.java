class Solution {
    public int equalLength(int[] arr) {
       int ans=arr[0];
       for(int i=1;i<arr.length;i++)
       {
           ans=gcd(ans,arr[i]);
           if(ans==1)
           {
               return 1;
           }
       }
       return ans;
        
    }
    public int gcd(int a,int b)
    {
        while(b!=0)
        {
            int temp=b;
            b=a%b;
            a=temp;
            
        }
        return a;
    }
}