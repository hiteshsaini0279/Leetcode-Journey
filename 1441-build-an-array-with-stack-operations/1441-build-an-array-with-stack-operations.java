class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans= new ArrayList<>();
        Stack<Integer> s= new Stack<>();
        int idx=0;
        int count=0;
        for(int i =1; i<=n; i++){
            if(count==target.length){
                 break;
         }
         
    if(target[idx]!=i){
    s.push(i);
    s.pop();
  
    ans.add("Push");
    ans.add("Pop");
}else{
    s.push(i);
   ans.add("Push");
 if(target.length<=idx){
    break;
 } else{
      idx++;
 }
   count++;
}
        }
        return ans;
    }
}