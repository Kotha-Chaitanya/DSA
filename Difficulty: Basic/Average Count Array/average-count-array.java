class Solution {
    public int[] countArray(int[] arr, int x) {
       HashMap<Integer,Integer> map=new HashMap<>();
       for(int i=0;i<arr.length;i++)
       {
           map.put(arr[i],map.getOrDefault(arr[i],0)+1);
       }
       int temp[]=new int[arr.length];
       for(int i=0;i<arr.length;i++)
       {
          int num=(int) Math.floor((arr[i]+x)/2);
          temp[i]=map.getOrDefault(num,0);
       }
      
       return temp;
    }
}
