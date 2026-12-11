class Solution {
    public String countryAtWar(int[] arr1, int[] arr2) {
        int c1=0;
        int c2=0;
       for(int i=0;i<arr1.length;i++)
       {
           if(arr1[i]>arr2[i])
           {
               c1++;
           }
           else if(arr1[i]<arr2[i])
           {
               c2++;
           }
           
       }
       if(c1>c2)
       {
           return "A";
       }
       else if(c2>c1)
       {
           return "B";
       }
       return "DRAW";
        
    }
}