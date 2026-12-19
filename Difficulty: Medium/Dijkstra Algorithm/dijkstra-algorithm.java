class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src) {
        ArrayList<Integer> dist = new ArrayList<>();
        for (int i = 0; i < adj.size(); i++) {
            dist.add(Integer.MAX_VALUE);
        }

        dist.set(src, 0);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] arr = pq.poll();
            int node = arr[0];
            int cur_dist = arr[1];

            if (cur_dist > dist.get(node)) continue;

            for (ArrayList<Integer> al : adj.get(node)) {
                int adj_node = al.get(0);
                int adj_dist = al.get(1);

                if (cur_dist + adj_dist < dist.get(adj_node)) {
                    dist.set(adj_node, cur_dist + adj_dist);
                    pq.add(new int[]{adj_node, cur_dist + adj_dist});
                }
            }
        }
        return dist;
    }
}
