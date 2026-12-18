class Solution {
    public int evenNumberBitwiseORs(int[] nums) {
        int n=nums.length;
        ArrayList<Integer> list= new ArrayList<>();
        for(int i=0; i<n; i++){
            if(nums[i]%2==0){
                list.add(nums[i]);
            }
        }
        if(list.size()==0){
            return 0;
        }else if(list.size()==1){
return list.get(0);
        }else{
            int ans=list.get(0);
            for(int i=1; i<list.size(); i++){
            ans=ans|list.get(i);
            }
              return ans;
        }
      
    }
}