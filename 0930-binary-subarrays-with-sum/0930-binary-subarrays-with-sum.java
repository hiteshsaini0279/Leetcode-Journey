class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
      int n=nums.length;
int ans=0;
      for(int i=0; i<n; i++){
        int total=0;
        for(int j=i; j<n; j++){
                        total+=nums[j];
        if(total>goal){
            break;
        }
        if(total==goal){
            ans++;
        }
   
        }
      }
      return ans;  
    }
}