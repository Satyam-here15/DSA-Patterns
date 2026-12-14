class Solution {
    public int totalFruit(int[] fruits) {
      int low=0;
      int high=0;
      int maxLen = 0;
      int n = fruits.length;
       Map<Integer,Integer> mp = new HashMap<>();
      while(high<n){
        mp.put(fruits[high],mp.getOrDefault(fruits[high],0)+1);
      
        // shrink window if more than 2 fruit types
        while(mp.size()>2){
                mp.put(fruits[low], mp.get(fruits[low]) - 1);
                if (mp.get(fruits[low]) == 0)
                    mp.remove(fruits[low]);
                low++;
        }
        maxLen = Math.max(maxLen, high - low + 1);
        high++;
        }
        return maxLen;
    }
}