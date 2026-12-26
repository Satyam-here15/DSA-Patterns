//  ====================================== BRUTE FORCE ============================================
// class Solution {
//     public long countBadPairs(int[] nums) {
//         int n = nums.length;
//         long count=0;
//         for(int i=0;i<n;i++){
//             for(int j=i+1;j<n;j++){
//                 if(j-i != nums[j]-nums[i]){
//                     count++;
//                 }
//             }
//         }
//         return count;
//     }
// }


// ======================================= OPTIMIZED CODE ====================================================

import java.util.*;

class Solution {
    public long countBadPairs(int[] nums) {

        int n = nums.length;

        long totalPairs = (long) n * (n - 1) / 2;

        HashMap<Integer, Integer> map = new HashMap<>();

        long goodPairs = 0;

        for (int i = 0; i < n; i++) {

            int key = i - nums[i];

            goodPairs += map.getOrDefault(key, 0);

            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        return totalPairs - goodPairs;
    }
}