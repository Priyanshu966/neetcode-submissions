class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1;
        
        int countZero = 0;
        for(int num : nums){
            if(num == 0){
                countZero += 1;
            }else{
                product *= num;
            }
        }

        int[] res = new int[nums.length];

        for(int i = 0; i < nums.length; i++){
            if(countZero > 1){
                return res;
            }

            if(countZero == 0){
                res[i] = product / nums[i];
            }else if(countZero == 1 && nums[i] == 0){
                res[i] = product;
            }
        }
        return res;
        
    }
}  
