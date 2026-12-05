class Solution {
    public static  boolean nonDecreasing(ArrayList<Integer> list){
        int n=list.size();
        for(int i=0; i+1<n; i++ ){
         if(list.get(i)>list.get(i+1)){
            return false;
         }
        }
return true;
    }
    public int minimumPairRemoval(int[] nums) {
        int n =nums.length;
        int ans=0;
        ArrayList<Integer> list= new ArrayList<>();
        for(int i=0; i<n; i++){
            list.add(nums[i]);
        }
        if(nonDecreasing(list)){
            return ans;
        }
        boolean bp=false;
        while(!bp){
            int idx=-1;
            int idx2=-1;
            int min=Integer.MAX_VALUE;
            for(int i=0; i+1<list.size(); i++){
                if(list.get(i)+list.get(i+1)<min){
                     min=list.get(i)+list.get(i+1);
                     idx=i;
                     idx2=i+1;
                }
            }
            if(idx!=-1&&idx2!=-1){
list.set(idx, list.get(idx) + list.get(idx2));
list.remove(idx2);
  ans++;
  if(nonDecreasing(list)){
           break;
        }
            }
        }
        return ans;
    }
}