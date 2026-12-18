class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer,Integer> freq = new HashMap<>();

        for(int num : nums){
            freq.put(num,freq.getOrDefault(num,0) + 1);
        }

        int[] res = new int[k];
        int i = 0; 
        for(int j = 1; j <= k; j++){
            int maxFreq = 0;
            int maxKey = 0;
            for(Map.Entry<Integer,Integer> entry: freq.entrySet()){
                if(entry.getValue() > maxFreq){
                    maxFreq = entry.getValue();
                    maxKey = entry.getKey();
                }
            }
        res[i++] = maxKey;
        freq.put(maxKey,0);
         
        }

        return res;
        
    }
}
