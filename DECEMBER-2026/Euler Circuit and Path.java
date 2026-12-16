class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int start = -1;
        int oddCount = 0;

        for (int i = 0; i < n; i++) {
            int deg = adj.get(i).size();
            if (deg > 0 && start == -1) {
                start = i;
            }
            if ((deg & 1) == 1) {
                oddCount++;
            }
        }

        if (start == -1) {
            return 2;
        }

        boolean[] visited = new boolean[n];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) {
                return 0;
            }
        }

        if (oddCount == 0) {
            return 2;
        }
        return oddCount == 2 ? 1 : 0;
    }
}