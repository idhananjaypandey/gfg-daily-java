class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        if (n <= 1) return n;

        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int deques = 1;
        int phase = 0;

        for (int i = 1; i < n; i++) {
            int prevIdx = pairs[i - 1][1];
            int currIdx = pairs[i][1];

            if (phase == 0) {
                if (currIdx > prevIdx) {
                    phase = 1;
                }
            } else {
                if (currIdx < prevIdx) {
                    deques++;
                    phase = 0;
                }
            }
        }

        return deques;
    }
}