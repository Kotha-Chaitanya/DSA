class Solution {
    public int maxTripletSum(List<Integer> arr) {
      Collections.sort(arr);
      int s=0;
      for(int i=arr.size()-1;i>=arr.size()-3;i--)
      {
          s=s+arr.get(i);
      }
      return s;
    }
}
