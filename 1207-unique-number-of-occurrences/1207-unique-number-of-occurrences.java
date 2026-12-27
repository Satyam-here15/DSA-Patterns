import java.util.*;

class Solution {
    public boolean uniqueOccurrences(int[] arr) {

        Map<Integer, Integer> mp = new HashMap<>();

        // Count occurrences
        for (int num : arr) {
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }
        
        // Check whether frequencies are unique
        Set<Integer> set = new HashSet<>();

        for (int freq : mp.values()) {
            if (set.contains(freq)) {
                return false;
            }
            set.add(freq);
        }

        return true;
    }
}