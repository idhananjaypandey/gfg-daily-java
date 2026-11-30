class Solution {
    private static final int MOD = 1_000_000_007;

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int[] memo = new int[n];
        Arrays.fill(memo, -1);
        return dfs(u, v, adj, memo);
    }

    private int dfs(int curr, int dest, ArrayList<ArrayList<Integer>> adj, int[] memo) {
        if (curr == dest) {
            return 1;
        }
        if (memo[curr] != -1) {
            return memo[curr];
        }

        long totalPaths = 0;
        for (int next : adj.get(curr)) {
            totalPaths = (totalPaths + dfs(next, dest, adj, memo)) % MOD;
        }

        memo[curr] = (int) totalPaths;
        return memo[curr];
    }
}