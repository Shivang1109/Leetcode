class Solution {
    static final long MOD = 1_000_000_007L;
    static long power(long a ,long b){
        long ans = 1;
        while(b > 0){
            if(b % 2 == 1){
                ans = (ans*a) % MOD;
            }
            a = (a * a) % MOD;
            b = b/2;
        }
        return ans;
    }
    public int countValidStrings(int n, int k) {
        long first = power(26, Math.min(n,k));
        long second = power(25, Math.max(0,n-k));
        return (int) ((first * second) % MOD);
    }
}