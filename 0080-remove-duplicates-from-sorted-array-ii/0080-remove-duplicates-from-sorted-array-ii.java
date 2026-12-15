class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int freq[]= new int[10001];
        int negativefreq[]= new int[10001];
        int k=0;
        for(int i=0; i<n; i++){
            if(nums[i]==0&&freq[0]<2){
                nums[k]=nums[i];
                freq[0]++;
                k++;
            }else if(nums[i]>0 && freq[nums[i]]<2){
                    nums[k]=nums[i];
                freq[nums[i]]++;
                k++;
            }else if(nums[i]<0 && negativefreq[Math.abs(nums[i])]<2){
                    nums[k]=nums[i];
                negativefreq[Math.abs(nums[i])]++;
                k++;
            }

            }
        return k;
    }
}