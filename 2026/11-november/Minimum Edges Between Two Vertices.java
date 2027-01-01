class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        if (u == v) {
            return 0;
        }

        int n = adj.size();
        boolean[] visited = new boolean[n];
        Queue<int[]> queue = new ArrayDeque<>();

        visited[u] = true;
        queue.offer(new int[]{u, 0});

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int node = curr[0];
            int dist = curr[1];

            for (int neighbor : adj.get(node)) {
                if (neighbor == v) {
                    return dist + 1;
                }
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(new int[]{neighbor, dist + 1});
                }
            }
        }

        return -1;
    }
}