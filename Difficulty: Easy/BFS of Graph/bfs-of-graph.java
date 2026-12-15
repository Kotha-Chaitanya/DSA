class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
       ArrayList<Integer>al=new ArrayList<>();
       Queue<Integer>q=new LinkedList<>();
       boolean vis[]=new boolean [adj.size()];
       q.add(0);
       while(!q.isEmpty())
       {
           
           int node=q.poll();
           if(vis[node])
           continue;
           vis[node]=true;
           al.add(node);
           for(int i:adj.get(node))
           {
               if(!vis[i])
               {
                   q.add(i);
               }
           }
           
       }
       return al;
        
    }
}