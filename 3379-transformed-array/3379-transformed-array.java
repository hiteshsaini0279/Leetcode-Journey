class Solution {
    public static int leftVal(int arr[], int left, int idx){
ArrayList<Integer> list= new ArrayList<>();
for(int i=idx; i>=0; i--){
    list.add(arr[i]);
}
for(int i =arr.length-1; i>idx; i--){
    list.add(arr[i]);
}
return list.get((left%(arr.length)));
    }
    public int[] constructTransformedArray(int[] nums) {
        int n=nums.length;
        int res[]= new int[n];
        for(int i=0; i<n; i++){
        if(nums[i]>0){
          
                res[i]=nums[(nums[i]+i)%n];
            
        }else if(nums[i]==0){
res[i]=nums[i];
        }else{
          int val=Math.abs(nums[i]);
                res[i]=leftVal(nums,val,i);
        }
        }
        return res;
    }
}