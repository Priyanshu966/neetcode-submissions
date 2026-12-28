class Solution {
    public String destCity(List<List<String>> paths) {
        HashSet<String> set = new HashSet<>();

        for(int i = 0; i < paths.size(); i++){
            String start = paths.get(i).get(0);
            set.add(start);  
        }

        for(int i = 0; i < paths.size(); i++){
            String dest = paths.get(i).get(1);
            if(!set.contains(dest)){
                return dest;
            }
        }

        return paths.get(0).get(0);

    }
}
