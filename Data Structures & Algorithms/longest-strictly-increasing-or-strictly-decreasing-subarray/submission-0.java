class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int maxInc = 1;
        int maxDec = 1;
        
        int inc = 1;
        int dec = 1;
        for(int i = 1; i < nums.length; i++){
            if(nums[i] > nums[i - 1]){
                inc++;
            }else{
                maxInc = Math.max(inc,maxInc);
                inc = 1;
            }
            if(nums[i] < nums[i - 1]){
                dec++;
            }else{
                maxDec = Math.max(dec,maxDec);
                dec = 1;
            }

        }
        maxInc = Math.max(inc,maxInc);
        maxDec = Math.max(dec,maxDec);

        return Math.max(maxDec,maxInc);

        
    }
}