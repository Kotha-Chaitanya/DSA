class Solution {
    public boolean isMajority(int[] arr) {
       HashMap<Integer,Integer> map=new HashMap<>();
       int n=arr.length;
       for(int i=0;i<arr.length;i++)
       {
           map.put(arr[i],map.getOrDefault(arr[i],0)+1);
       }
       for(int num:map.keySet())
       {
           if(map.get(num)>n/2)
           {
               return true;
           }
       }
       return false;
    }
}