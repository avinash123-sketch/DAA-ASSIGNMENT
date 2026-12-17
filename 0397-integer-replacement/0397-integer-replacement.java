class Solution {
    public int integerReplacement(int n) {
        return solve((long)n);
    }
    public int solve(long n){
        if(n == 1){
            return 0;
        } 
        if(n % 2 == 0){
            return 1 + solve(n/2);
        }
        if(n == 3 || n % 4 == 1){
            return 1+ solve(n-1);
        }
        return 1+solve(n+1);
    }
}