class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] color = new int[n];
        Arrays.fill(color, -1);

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (color[i] != -1) {
                continue;
            }

            color[i] = 0;
            queue.offer(i);

            while (!queue.isEmpty()) {
                int curr = queue.poll();

                for (int neighbor : adj.get(curr)) {
                    if (color[neighbor] == -1) {
                        color[neighbor] = 1 - color[curr];
                        queue.offer(neighbor);
                    } else if (color[neighbor] == color[curr]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}