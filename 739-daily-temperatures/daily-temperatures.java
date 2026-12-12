class Solution {
    public int[] dailyTemperatures(int[] arr) {
        int temp[]=new int [arr.length];
        Stack<Integer> st=new Stack<>();
        for(int i=arr.length-1;i>=0;i--)
        {
            while(!st.isEmpty() && arr[st.peek()]<=arr[i])
            {
                st.pop();
            }
            if(st.isEmpty())
            {
                temp[i]=0;
            }
            else
            {
               temp[i]=st.peek()-i;
            }
              st.push(i);
        }
       return temp;
    }
}