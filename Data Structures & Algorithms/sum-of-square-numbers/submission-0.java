class Solution {
    public boolean checkPerfect(long n){
        long sqrt = (long)Math.sqrt(n);
        return sqrt * sqrt == n;
            
    }

    public boolean judgeSquareSum(int c) {
        if(c == 0 || c == 1){
            return true;
        }

        for(long i = 1; i * i <= c; i++){
            if(checkPerfect(c - i * i)){
                return true;
            }
        }
        return false;
    }
}
