class Solution {
    public static  long diffMoves(int number, int arr[]){
        int n=arr.length;
        long ans=0;
        for(int i=0; i<n; i++){
ans += Math.abs((long) number - arr[i]);
        }
        return ans;
    }
    public int minMoves2(int[] nums) {
   long ans = Long.MAX_VALUE;
        for(int i =0; i<nums.length; i++){
        long val=diffMoves(nums[i],nums);
           ans=Math.min(ans,val);
        }
        return (int)ans;
    }
}