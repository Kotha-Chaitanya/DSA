class Solution {
    public int findMissing(int[] arr1, int[] arr2) {
        int s1=0;
        for(int i=0;i<arr1.length;i++)
        {
            s1=s1+arr1[i];
        }
        int s2=0;
        for(int j=0;j<arr2.length;j++)
        {
            s2=s2+arr2[j];
        }
        return s1-s2;
        
    }
}