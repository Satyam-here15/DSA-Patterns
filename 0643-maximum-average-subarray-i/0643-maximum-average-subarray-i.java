class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double sum = 0;
        double maxsum=Double.NEGATIVE_INFINITY;
        int i=0,j=0;

        while(j<n){
            sum += nums[j];
        
        while(j-i+1==k){
        double avg = sum/k;
        maxsum = Math.max(maxsum,avg);
        sum-=nums[i];
        i++;
        }
         j++;
        }
       
        return maxsum;
    }
}