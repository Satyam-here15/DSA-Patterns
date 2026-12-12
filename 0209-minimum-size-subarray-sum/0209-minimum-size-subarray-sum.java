class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int n = nums.length;
       int sum = 0;
       int minlen = Integer.MAX_VALUE;

       int i=0,j=0;

       while(j<n){
        sum += nums[j];

        while(sum>=target){
        int len = j-i+1;
        minlen = Math.min(len,minlen);
        sum -= nums[i];
        i++;
        }
        j++;
       }   
        return (minlen==Integer.MAX_VALUE)?0:minlen;
    }
}