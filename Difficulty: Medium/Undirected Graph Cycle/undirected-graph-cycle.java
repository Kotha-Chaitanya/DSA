class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        boolean[] vis = new boolean[v];
        for(int i = 0; i < v; i++) {
            if(!vis[i]) {
                if(cycle(i, adj, vis)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean cycle(int src, ArrayList<ArrayList<Integer>> adj, boolean[] vis) {

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{src, -1});
        vis[src] = true;

        while(!q.isEmpty()) {

            int[] curr = q.poll();

            int node = curr[0];
            int parent = curr[1];

            for(int adjnode : adj.get(node)) {

                if(!vis[adjnode]) {
                    vis[adjnode] = true;
                    q.add(new int[]{adjnode, node});
                }
                else if(adjnode != parent) {
                    return true;
                }
            }
        }

        return false;
    }
}