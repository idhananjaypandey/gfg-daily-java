class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int v = adj.size();
        if (x >= v) return -1;
        if (x == 0) return 0;

        boolean[] visited = new boolean[v];
        Queue<Integer> queue = new ArrayDeque<>();
        
        queue.offer(0);
        visited[0] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            level++;
            
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                
                for (int neighbor : adj.get(curr)) {
                    if (neighbor == x) return level;
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
        }

        return -1;
    }
}