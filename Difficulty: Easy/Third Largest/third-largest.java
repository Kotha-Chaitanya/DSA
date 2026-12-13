class Solution {
    public int thirdLargest(List<Integer> arr) {
       Collections.sort(arr);
       int n=arr.size();
       if(n>=3)
       {
           return arr.get(n-3);
       }
      return -1;
        
    }
}