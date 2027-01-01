class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        int n = adj.size();
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[dest] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{dest, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > dist[u]) continue;

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();
        if (dist[src] == Integer.MAX_VALUE) {
            path.add(-1);
            return path;
        }

        int curr = src;
        path.add(curr);
        while (curr != dest) {
            int nextNode = Integer.MAX_VALUE;
            for (ArrayList<Integer> edge : adj.get(curr - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);
                if (dist[v] != Integer.MAX_VALUE && w + dist[v] == dist[curr]) {
                    if (v < nextNode) {
                        nextNode = v;
                    }
                }
            }
            curr = nextNode;
            path.add(curr);
        }

        return path;
    }
}