class Solution {
    public boolean validPath(int n, int[][] edges, int s, int d) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean vis[] = new boolean[n];
        return dfs(s, d, adj, vis);
    }

    boolean dfs(int s, int d, ArrayList<ArrayList<Integer>> adj, boolean vis[]) {
        if(s == d) {
            return true;
        }
        vis[s] = true;
        for(int i : adj.get(s)) {
            if(!vis[i]) {
                if(dfs(i, d, adj, vis)) {
                    return true;
                }
            }
        }
        return false;
    }
}