// class Solution {
//     public boolean checkSubarraySum(int[] nums, int k) {
//         int n = nums.length;
//         int pref[] = new int[n];
//         pref[0] = nums[0];
//         for(int i=1;i<n;i++){
//             pref[i] = pref[i-1]+nums[i];
//             if(pref.length >=2 && pref[i]%k==0){
//             return true;
//         }
//         }
        
//         return false;
//     }
// }

// =============================== OPTIMIZED CODE ====================================================

import java.util.*;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {

            sum += nums[i];

            int rem = sum % k;

            if (map.containsKey(rem)) {

                if (i - map.get(rem) >= 2) {
                    return true;
                }

            } else {
                map.put(rem, i);
            }
        }

        return false;
    }
}