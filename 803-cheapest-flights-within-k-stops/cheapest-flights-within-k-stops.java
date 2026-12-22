class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] f : flights) {
            ArrayList<Integer> al = new ArrayList<>();
            al.add(f[1]);
            al.add(f[2]);

            adj.get(f[0]).add(al);
        }

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a,b) -> Integer.compare(a[0],b[0]));

        int[] min_stops = new int[n];
        Arrays.fill(min_stops, Integer.MAX_VALUE);

        pq.add(new int[]{0, src, 0});

        while(!pq.isEmpty()) {

            int[] arr = pq.poll();

            int cost = arr[0];
            int node = arr[1];
            int stops = arr[2];

            if(node == dst)
                return cost;

            if(stops >= min_stops[node])
                continue;

            min_stops[node] = stops;

            if(stops > k)
                continue;

            for(ArrayList<Integer> al : adj.get(node)) {

                int adj_node = al.get(0);
                int wt = al.get(1);

                pq.add(new int[]{cost + wt, adj_node, stops + 1});
            }
        }

        return -1;
    }
}