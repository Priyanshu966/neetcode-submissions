class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] maxCount = new int[n];

        int max = 0;
        for(int i = n - 1; i >= 0; i--){
            maxCount[i] = max;
            if(prices[i] > max){
                max = prices[i];
            }
        }

        int maxProfit = 0;

        for(int i = 0; i < n; i++){
            if(maxCount[i] > prices[i]){
                int profit = maxCount[i] - prices[i];
                maxProfit = Math.max(profit,maxProfit);
            }
        }

        return maxProfit;
        
    }
}
