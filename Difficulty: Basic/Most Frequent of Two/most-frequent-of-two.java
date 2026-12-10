class Solution {
    public int moreFrequent(List<Integer> arr, int x, int y) {
        int c1=0;
        int c2=0;
        for(int i=0;i<arr.size();i++)
        {
            if(arr.get(i)==x)
            {
                c1++;
            }
            else if(arr.get(i)==y)
            {
                c2++;
            }
        }
        if(c2>c1)
        return y;
        else if(c1>c2)
        return x;
        return Math.min(x,y);
        
        
    }
}