class Solution {
    public int bulbSwitch(int n) {
        return count(n,1);
    //  return (int)Math.sqrt(n);   
    }
    public int count(int n, long i){
        if(i * i > n) {
            return 0;
        }
        return 1 + count(n, i + 1);

    }
}