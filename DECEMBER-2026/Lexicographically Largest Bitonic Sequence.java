class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long rangeSize = (long) r - l + 1;
        long maxLen = 2 * rangeSize - 1;
        if (n < 3 || rangeSize < 2 || n > maxLen) {
            return new int[]{-1};
        }

        int maxDrop = r - l;
        int minPeakIdx = Math.max(1, n - 1 - maxDrop);
        int maxPeakIdx = Math.min(n - 2, maxDrop);
        if (minPeakIdx > maxPeakIdx) {
            return new int[]{-1};
        }

        int peakIdx = minPeakIdx;
        int[] ans = new int[n];
        ans[peakIdx] = r;

        int val = r - 1;
        for (int i = peakIdx - 1; i >= 0; i--) {
            ans[i] = val--;
        }

        val = r - 1;
        for (int i = peakIdx + 1; i < n; i++) {
            ans[i] = val--;
        }

        return ans;
    }
}