class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        int ans=0;
        long prefixSum[]= new long[n];
        prefixSum[0]=nums[0];
        for(int i=1; i<n; i++){
          prefixSum[i]=(long)prefixSum[i-1]+(long)nums[i];
        }
        for(int i=0; i+1<n; i++){
            int end=i;
            int start=i+1;
            long leftSum=0;
            long rightSum=0;
            leftSum=prefixSum[end];
            rightSum=start==0?prefixSum[n-1]:prefixSum[n-1]-prefixSum[start-1];
            if(leftSum>=rightSum){
         ans++;
            }
        }
        return ans;
    }
}