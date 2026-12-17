class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int[] prefixSum = new int[n + 1];

        for(int i = 0; i < nums.length; i++){
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        for(int i = 0; i < nums.length; i++){
            int rightSum = prefixSum[n] - prefixSum[i + 1];
            if(rightSum == prefixSum[i]){
                return i;
            }
        }

        return -1;
        
    }
}