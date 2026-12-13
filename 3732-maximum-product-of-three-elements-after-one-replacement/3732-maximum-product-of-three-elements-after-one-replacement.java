class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        ArrayList<Integer> list= new ArrayList<>();
        list.add(Math.abs(nums[0]));
         list.add(Math.abs(nums[1])); list.add(Math.abs(nums[n-1])); list.add(Math.abs(nums[n-2]));

       long max=0;
         for(int i=0; i<list.size(); i++){
            for(int j=i+1; j<list.size(); j++){
              max = Math.max(max, (long)list.get(i) * list.get(j));
            }
         }
         return max*100000;
    }
}