class Solution {
    public int pivotIndex(int[] nums) {
        if(nums.length == 1){
            return 0;
        }
        HashMap<Integer,Integer> leftSum = new HashMap<>();
        HashMap<Integer,Integer> rightSum = new HashMap<>();

        int sum = 0;
        leftSum.put(0,0);
        for(int i = 1; i < nums.length; i++){
            sum += nums[i - 1];
            leftSum.put(i,sum);
        }

        sum = 0;
        rightSum.put(nums.length -1,0);
        for(int i = nums.length - 2; i >= 0; i--){
            sum += nums[i + 1];
            rightSum.put(i,sum);
        }

        for(int i = 0; i < nums.length; i++){
            if(leftSum.get(i).equals(rightSum.get(i))){
                return i;
            }
        }

        return -1;

        
    }
}