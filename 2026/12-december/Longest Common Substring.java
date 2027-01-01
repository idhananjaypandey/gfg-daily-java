class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        if (n == 0 || m == 0) {
            return 0;
        }

        int[] dp = new int[m + 1];
        int ans = 0;

        for (int i = 1; i <= n; i++) {
            char c1 = s1.charAt(i - 1);
            for (int j = m; j >= 1; j--) {
                if (c1 == s2.charAt(j - 1)) {
                    dp[j] = dp[j - 1] + 1;
                    if (dp[j] > ans) {
                        ans = dp[j];
                    }
                } else {
                    dp[j] = 0;
                }
            }
        }

        return ans;
    }
}