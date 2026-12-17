class Solution {
    public boolean canFinish(int numCourses, int[][] mat) {
           ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
         for(int i=0;i<numCourses;i++)
         {
            adj.add(new ArrayList<>());
         }
         for(int i=0;i<mat.length;i++)
         {
            adj.get(mat[i][1]).add(mat[i][0]);
         }
         ArrayList<Integer>ans=new ArrayList<>();
         int ind[]=new int[adj.size()];
         for(ArrayList<Integer> al:adj)
         {
            for(int i:al)
            {
                ind[i]++;
            }
         }
         Queue<Integer>q=new LinkedList<>();
         for(int i=0;i<ind.length;i++)
         {
             if(ind[i]==0)
             {
                 q.add(i);
             }
         }
         while(!q.isEmpty())
         {
             int node=q.poll();
             ans.add(node);
             for(int i:adj.get(node))
             {
                 ind[i]--;
                 if(ind[i]==0)
                 {
                     q.add(i);
                 }
             }
         }
         return ans.size()==numCourses;
    }
}