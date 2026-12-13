class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visitTime = new int[n];
        int maxLen = -1;
        int timer = 1;

        for (int i = 0; i < n; i++) {
            if (visitTime[i] != 0) {
                continue;
            }
            int startTime = timer;
            int curr = i;

            while (curr != -1 && visitTime[curr] == 0) {
                visitTime[curr] = timer++;
                curr = adj.get(curr).isEmpty() ? -1 : adj.get(curr).get(0);
            }

            if (curr != -1 && visitTime[curr] >= startTime) {
                maxLen = Math.max(maxLen, timer - visitTime[curr]);
            }
        }

        return maxLen;
    }
}