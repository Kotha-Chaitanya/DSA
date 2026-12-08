class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
 
        ArrayList<Integer> list=new ArrayList<>();
        int ans[]=new int[arr.length+1];

        for(int i=1;i<=arr.length;i++){
            ans[i]=arr[i-1]+ans[i-1];
        }
        for(int[] mat:queries){
            int start=mat[0];
            int end=mat[1];
            if(start==1)    
            list.add(ans[end]);
            else{
            int val=ans[end]-ans[start-1];
            list.add(val);}
        }
        return list;
    }
}