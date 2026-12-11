class Solution {
    public boolean isProductEven(ArrayList<Integer> arr) {
       int p=1;
       for(int i=0;i<arr.size();i++)
       {
           p=p*arr.get(i);
       }
       if(p%2==0)
       {
           return true;
       }
       return false;
    }
}