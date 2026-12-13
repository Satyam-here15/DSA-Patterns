class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> ans = new HashSet<>();

        int k = 10;
        for(int i=0; i<=s.length()-k; i++){
            String x = s.substring(i, i+k);
            if(seen.contains(x)){
                ans.add(x);
            }

            seen.add(x);
        }

        return new ArrayList<>(ans);    
    }
}