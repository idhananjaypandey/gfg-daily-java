class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        if (V <= 1) return 0;

        // Step 1: Run BFS from node 0 to find one endpoint of the diameter
        int[] firstPass = bfs(0, adj, V);
        int farthestNode = firstPass[0];

        // Step 2: Run BFS from that endpoint to find the actual diameter
        int[] secondPass = bfs(farthestNode, adj, V);
        return secondPass[1];
    }

    // Helper method returning {farthestNode, maxDistance}
    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj, int V) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        
        queue.offer(start);
        visited[start] = true;
        
        int farthestNode = start;
        int distance = -1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            distance++;
            
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                farthestNode = curr;
                
                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
        }
        
        return new int[]{farthestNode, distance};
    }
}