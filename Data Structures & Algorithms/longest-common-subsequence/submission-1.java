class Solution {
    int[][] storage;

    public int lcs(String text1,String text2,int i , int j){
        if(i == text1.length() || j == text2.length()){
            return 0;
        }

        if(storage[i][j] != -1){
            return storage[i][j];
        }

        if(text1.charAt(i) == text2.charAt(j)){
            storage[i][j] =  1 + lcs(text1,text2,i + 1, j + 1);
        }else{
            int a = lcs(text1,text2,i + 1, j);
            int b = lcs(text1,text2,i, j + 1);
            storage[i][j] = Math.max(a,b);
        }
        return storage[i][j];
    }
    public int longestCommonSubsequence(String text1, String text2) {
        storage = new int[text1.length()][text2.length()];
        for(int i = 0; i < text1.length(); i++){
            for(int j = 0; j < text2.length(); j++){
                storage[i][j] = -1;
            }
        }

        return lcs(text1,text2,0,0);

        
    }
}
