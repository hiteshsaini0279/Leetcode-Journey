class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n=nums.length;
        int ans=0;
        for(int i=0; i<n; i++){
            int multi=1;
            for(int j=i;  j<n; j++){
                multi*=nums[j];
                if(multi<k){
                    ans++;
                }else{
                    break;
                }
            }
        }
        return ans;
    }
}