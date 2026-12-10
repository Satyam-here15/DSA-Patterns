class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
      int n = nums.length;
      long sum =0;
      long maxsum =0;
      int i=0;
      int j=0;
      Map<Integer,Integer> mp = new HashMap<>();
       for( j = 0; j < n; j++){
     mp.put(nums[j], mp.getOrDefault(nums[j], 0) + 1);
     sum += nums[j];
     if (j - i + 1 == k) {

                // Check if all elements are distinct
                if (mp.size() == k) {
                    maxsum = Math.max(maxsum, sum);
                }

                // Remove outgoing element
                sum -= nums[i];

                mp.put(nums[i], mp.get(nums[i]) - 1);

                if (mp.get(nums[i]) == 0) {
                    mp.remove(nums[i]);
                }

                // Slide window
                i++;
            }
        }

        return maxsum;
      }

    
}