class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long prefix[]= new long[n];
        prefix[0]=nums[0];
        for(int i=1; i<n; i++){
            prefix[i]= prefix[i-1]+nums[i];
        }
                long min = Long.MAX_VALUE;
                int ans=0;
        for(int i=0; i<n; i++){
            long first=prefix[i]/(i+1);
            long second=0;
            if(i!=n-1){
                second=(prefix[n-1]-prefix[i])/(n-(i+1));
            }else{
                second=0;
            }
        long diff=Math.abs(first-second);
        if(min>diff){
            min=diff;
            ans=i;
        }
        }
        return ans;
    }
}