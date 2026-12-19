class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int ans=0;
        boolean vis[]=new boolean[adj.size()];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
                pq.add(new int[]{0, 0});

                while (!pq.isEmpty()) {
                    int[] arr = pq.poll();
                    int node = arr[0];
                    int cur_dist = arr[1];
                    if(vis[node])
                    continue;
                    vis[node]=true;
                    ans+=cur_dist;
                    for (ArrayList<Integer> al : adj.get(node)) {
                        int adj_node = al.get(0);
                        int adj_dist = al.get(1);
                        if(!vis[adj_node])
                        pq.add(new int[] {adj_node,adj_dist});
                    }
                }
                return ans;
        
    }
}