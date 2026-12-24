class Solution {
    public int maxAscendingSum(int[] nums) {
        int sum = nums[0];
        int maxSum = 0;

        for(int i = 1; i < nums.length; i++){
            if(nums[i] <= nums[i - 1]){
                if(sum > maxSum){
                    maxSum = sum;
                }
                sum = 0;
            }
            sum += nums[i];

        }

        if(sum > maxSum){
            maxSum = sum;
        }

        return maxSum;
        
    }
}