class Solution {
    public int minimumRightShifts(List<Integer> nums) {
        ArrayList<Integer> list= new ArrayList<>();
        for(int i=0; i<nums.size(); i++){
            list.add(nums.get(i));
        }
        Collections.sort(list);
        if(list.equals(nums)){
            return 0;
        } 
        int idx=0;
for(int i =0; i<nums.size(); i++){
    if(nums.get(i)==list.get(0)){
 idx=i;
 break;
    }
}
ArrayList<Integer> ans= new ArrayList<>();
for(int i=idx; i<nums.size(); i++){
    ans.add(nums.get(i));

}
for(int i=0; i<idx; i++){
    ans.add(nums.get(i));
}
if(ans.equals(list)){
    return nums.size()-idx;
}
return -1;
    }
}