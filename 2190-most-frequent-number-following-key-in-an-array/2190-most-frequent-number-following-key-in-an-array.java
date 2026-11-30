class Solution {
    public static int  maxCount(int arr[],int idx,int key){
        int n=arr.length;
        int maxfreq=0;
        int ans=0;
        for(int i=idx; i<n; i++){
            if(arr[i-1]!=key)continue;
            int count=1;
            for(int j=i+1; j<n; j++){
   if(arr[i]==arr[j]&& arr[j - 1] == key){
    count++;
   }
            }
            if(count>maxfreq){
                maxfreq=count;
                ans=arr[i];
            }
        }
        return ans;
    }
    public int mostFrequent(int[] nums, int key) {
        int n=nums.length;
        int idx=0;
        for(int i=0; i<n; i++){
            if(nums[i]==key){
                idx=i;
                break;
            }
        }
        if(idx==n-1){
            return 0;
        }
return maxCount(nums,idx+1,key);
    }
}