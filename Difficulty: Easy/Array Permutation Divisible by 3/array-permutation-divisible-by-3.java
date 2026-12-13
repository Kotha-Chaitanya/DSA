class Solution {
    public boolean isPossible(int[] arr) {
        // code here
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            int n=arr[i];
            while(n>0)
            {
                sum=sum+n%10;
                n=n/10;
            }
        }
        return sum%3==0;
    }
}