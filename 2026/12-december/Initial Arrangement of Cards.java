class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            bit[i] = i & -i;
        }

        int maxPow = Integer.highestOneBit(n);
        int[] ans = new int[n];
        int pos = 0;

        for (int k = 1; k <= n; k++) {
            int rem = n - k + 1;
            pos = (pos + k) % rem;
            int target = pos + 1;

            int idx = 0;
            for (int step = maxPow; step > 0; step >>= 1) {
                int next = idx + step;
                if (next <= n && bit[next] < target) {
                    target -= bit[next];
                    idx = next;
                }
            }
            idx++;

            ans[idx - 1] = k;

            for (int i = idx; i <= n; i += i & -i) {
                bit[i]--;
            }
        }

        ArrayList<Integer> result = new ArrayList<>(n);
        for (int val : ans) {
            result.add(val);
        }
        return result;
    }
}