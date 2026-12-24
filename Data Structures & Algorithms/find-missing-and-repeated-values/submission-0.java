class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int rep = 1;
        int mis = 1;

        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(set.contains(grid[i][j])){
                    rep = grid[i][j];
                }
                set.add(grid[i][j]);


            }
        }

        for(int i = 1; i <= n * n; i++){
            if(!set.contains(i)){
                mis = i;
                break;
            }
        }


        return new int[]{rep,mis};
        
    }
}