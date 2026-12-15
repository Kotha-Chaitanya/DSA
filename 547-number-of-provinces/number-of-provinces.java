class Solution {
    public int findCircleNum(int[][] arr) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            ArrayList<Integer> temp = new ArrayList<>();
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] == 1 && i != j) {
                    temp.add(j);
                }
            }
            adj.add(temp);
        }
        int c = 0;
        ArrayList<Integer> al = new ArrayList<>();
        boolean vis[] = new boolean[adj.size()];
        for (int i = 0; i < adj.size(); i++) {
            if (vis[i] == false) {
                c++;
                dfs2(i, adj, vis, al);
            }
        }
        return c;
    }
    void dfs2(int node, ArrayList<ArrayList<Integer>> adj, boolean[] vis, ArrayList<Integer> al) {
        if (vis[node]) return;
        vis[node] = true;
        al.add(node);
        for (int i : adj.get(node)) {
            if (!vis[i]) {
                dfs2(i, adj, vis, al);
            }
        }
    }
}
