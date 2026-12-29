class Solution {
    public int minimumSubarrayLength(int[] nums, int k) {
        int n=nums.length;
int ans=Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            int total=0;
            int count=0;
            for(int j=i; j<n; j++){
                total=total|nums[j];
                count++;
                if(total>=k){
                    ans=Math.min(ans,count);
                }
            }
        }
        if(ans==Integer.MAX_VALUE){
            return -1;
        }
        return ans;
    }
}