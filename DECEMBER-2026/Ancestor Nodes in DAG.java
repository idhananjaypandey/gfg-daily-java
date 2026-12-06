class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>(v);
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>(v);

        for (int i = 0; i < v; i++) {
            revAdj.add(new ArrayList<>());
            ans.add(new ArrayList<>());
        }

        for (int u = 0; u < v; u++) {
            for (int next : adj.get(u)) {
                revAdj.get(next).add(u);
            }
        }

        for (int node = 0; node < v; node++) {
            boolean[] visited = new boolean[v];
            dfs(node, revAdj, visited);
            
            for (int i = 0; i < v; i++) {
                if (i != node && visited[i]) {
                    ans.get(node).add(i);
                }
            }
        }

        return ans;
    }

    private void dfs(int curr, ArrayList<ArrayList<Integer>> revAdj, boolean[] visited) {
        visited[curr] = true;
        for (int prev : revAdj.get(curr)) {
            if (!visited[prev]) {
                dfs(prev, revAdj, visited);
            }
        }
    }
}