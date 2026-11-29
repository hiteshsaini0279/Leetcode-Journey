class Solution {
    public static boolean dist(ArrayList<Integer> list){
        HashSet<Integer> set= new HashSet<>();
        for(int i=0; i<list.size(); i++){
        set.add(list.get(i));
        }
        return set.size()==list.size();
    }
    public int minimumOperations(int[] nums) {
        int n=nums.length;
          int ans=0;
        ArrayList<Integer> list= new ArrayList<>();
        for(int i=0; i<n; i++){
            list.add(nums[i]);
        }
        boolean bp= false;
        while(!bp){
            if(dist(list)){
                bp=true;
                break;
            }
            if(list.size()>3){
                 int  count=0;
                 while(count<3){
                    list.remove(0);
                    count++;
                 }
                 ans++;
            }else{
                if(!dist(list)){
                    ans++;
                    bp=true;
                }
            }
        }
        return ans;
    }
}