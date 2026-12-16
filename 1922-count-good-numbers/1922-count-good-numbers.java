class Solution {
    long mod = 1000000007;

    long Pow(long a, long b) {
        if (b == 0) return 1;

        long half = Pow(a, b / 2);
        long ans = (half * half) % mod;

        if (b % 2 == 1) ans = (ans * a) % mod;

        return ans;
    }

    public int countGoodNumbers(long n) {
        return (int)(Pow(5, (n + 1) / 2) * Pow(4, n / 2) % mod);
    }
}