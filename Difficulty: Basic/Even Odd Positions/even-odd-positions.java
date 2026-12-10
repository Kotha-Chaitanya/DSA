class Solution {

    public long totalFine(int date, int car[], int fine[]) {
        long  s=0;
       if(date%2==0)
       {
           for(int i=0;i<car.length;i++)
           {
               if(car[i]%2!=0)
               {
                   s=s+fine[i];
               }
           }
       }
       else if (date%2!=0)
       {
           for(int i=0;i<car.length;i++)
           {
               if(car[i]%2==0)
               {
                   s=s+fine[i];
               }
           }
       }
       return s;
        
    }
}