class Solution {
    public long zeroFilledSubarray(int[] nums) {
        int n=nums.length;
        long ans=0;
        long count=0;
for(int i =0; i<n; i++){
        if(nums[i]==0){
            count++;
        }else{
    long subArrays=(count*(count+1))/2;
    ans+=subArrays;
    count=0;
        }
       }
         long subArrays=(count*(count+1))/2;
    ans+=subArrays;
return ans;
    }
}