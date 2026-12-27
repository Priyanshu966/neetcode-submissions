class Solution {
    public boolean isCircularSentence(String sentence) {
        int n = sentence.length();
        if(n == 1){
            return true;
        }else if(sentence.charAt(0) != sentence.charAt(n - 1)){
            return false;
        }

        for(int i = 1; i < n - 1; i++){
            char ch = sentence.charAt(i);
            char prev = sentence.charAt(i - 1);
            char next = sentence.charAt(i + 1);
            if(ch == ' ' && prev != next){
                return false;
            }
        }

        return true;



    }
}
