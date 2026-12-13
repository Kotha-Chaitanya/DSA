class Solution {
    public int product(int arr[]) {
        long p=1;
        int mod=1000000007;
        for(int i=0;i<arr.length;i++)
        {
            p=(p*arr[i])%mod;
        }
        return (int) p;
        
    }
}