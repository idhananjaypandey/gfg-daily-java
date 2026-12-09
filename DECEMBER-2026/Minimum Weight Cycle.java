class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int u = 0; u < n; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (u < v) {
                    int dist = shortestPathExcludingEdge(n, adj, u, v, w);
                    if (dist != Integer.MAX_VALUE) {
                        ans = Math.min(ans, dist + w);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    private int shortestPathExcludingEdge(
            int n,
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int src,
            int target,
            int removedWeight) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});

        boolean skippedForward = false;
        boolean skippedBackward = false;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > dist[u]) {
                continue;
            }
            if (u == target) {
                return d;
            }

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (u == src && v == target && w == removedWeight && !skippedForward) {
                    skippedForward = true;
                    continue;
                }
                if (u == target && v == src && w == removedWeight && !skippedBackward) {
                    skippedBackward = true;
                    continue;
                }

                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        return dist[target];
    }
}