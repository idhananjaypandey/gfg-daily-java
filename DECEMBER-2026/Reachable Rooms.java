class Solution {
    public int reachableRooms(int n, int[][] gates) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] gate : gates) {
            adj.get(gate[0]).add(gate[1]);
        }

        int[] tin = new int[n + 1];
        int[] low = new int[n + 1];
        boolean[] onStack = new boolean[n + 1];
        int[] sccId = new int[n + 1];
        Arrays.fill(tin, -1);

        Deque<Integer> stack = new ArrayDeque<>();
        int[] timer = {0};
        int[] sccCount = {0};
        List<Integer> sccSizes = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (tin[i] == -1) {
                dfs(i, adj, tin, low, onStack, stack, sccId, timer, sccCount, sccSizes);
            }
        }

        int[] outDegree = new int[sccCount[0]];
        for (int u = 1; u <= n; u++) {
            for (int v : adj.get(u)) {
                if (sccId[u] != sccId[v]) {
                    outDegree[sccId[u]]++;
                }
            }
        }

        int sinkCount = 0;
        int answer = 0;
        for (int i = 0; i < sccCount[0]; i++) {
            if (outDegree[i] == 0) {
                sinkCount++;
                answer = sccSizes.get(i);
            }
        }

        return sinkCount == 1 ? answer : 0;
    }

    private void dfs(int u, List<List<Integer>> adj, int[] tin, int[] low, boolean[] onStack,
                     Deque<Integer> stack, int[] sccId, int[] timer, int[] sccCount, List<Integer> sccSizes) {
        tin[u] = low[u] = timer[0]++;
        stack.push(u);
        onStack[u] = true;

        for (int v : adj.get(u)) {
            if (tin[v] == -1) {
                dfs(v, adj, tin, low, onStack, stack, sccId, timer, sccCount, sccSizes);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], tin[v]);
            }
        }

        if (low[u] == tin[u]) {
            int size = 0;
            int id = sccCount[0]++;
            while (true) {
                int node = stack.pop();
                onStack[node] = false;
                sccId[node] = id;
                size++;
                if (node == u) {
                    break;
                }
            }
            sccSizes.add(size);
        }
    }
}