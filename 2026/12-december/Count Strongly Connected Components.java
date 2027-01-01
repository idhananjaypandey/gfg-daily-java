class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfsOrder(i, adj, visited, stack);
            }
        }

        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            transpose.add(new ArrayList<>());
        }
        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) {
                transpose.get(v).add(u);
            }
        }

        Arrays.fill(visited, false);
        int sccCount = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                sccCount++;
                dfsTranspose(node, transpose, visited);
            }
        }

        return sccCount;
    }

    private void dfsOrder(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> stack) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfsOrder(neighbor, adj, visited, stack);
            }
        }
        stack.push(node);
    }

    private void dfsTranspose(int node, ArrayList<ArrayList<Integer>> transpose, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : transpose.get(node)) {
            if (!visited[neighbor]) {
                dfsTranspose(neighbor, transpose, visited);
            }
        }
    }
}