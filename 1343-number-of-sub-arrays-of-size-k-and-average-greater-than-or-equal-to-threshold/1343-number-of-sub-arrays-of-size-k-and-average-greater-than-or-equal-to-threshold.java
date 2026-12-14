class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        
        int i=0;
        int j=0;
        int sum =0;
        int count=0;

        while(j<n){
                   while(j - i != k){
                    sum+=arr[j];
                    j++;
                   }
                   int avg=sum/k;
          if(avg>=threshold)count++;
          sum-=arr[i];
          i++;
        }
        return count;


    }
}