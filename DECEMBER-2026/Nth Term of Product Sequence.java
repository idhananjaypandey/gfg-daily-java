class Solution {
    private static final int MOD = 1_000_000_007;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) {
            return (int) (arr[n] % MOD);
        }

        long[] f = new long[n + 1];
        for (int i = 0; i < k; i++) {
            f[i] = arr[i] % MOD;
        }

        long prod = 1;
        for (int i = 0; i < k; i++) {
            prod = (prod * f[i]) % MOD;
        }

        for (int i = k; i <= n; i++) {
            f[i] = prod;
            if (f[i - k] % MOD != 0) {
                long inv = modPow(f[i - k], MOD - 2, MOD);
                prod = (prod * inv) % MOD;
                prod = (prod * f[i]) % MOD;
            } else {
                prod = 1;
                for (int j = i - k + 1; j <= i; j++) {
                    prod = (prod * f[j]) % MOD;
                }
            }
        }

        return (int) (f[n] % MOD);
    }

    private long modPow(long base, long exp, int mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                res = (res * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}