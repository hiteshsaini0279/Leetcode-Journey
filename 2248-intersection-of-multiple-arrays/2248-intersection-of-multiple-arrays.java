class Solution {
    public List<Integer> intersection(int[][] nums) {
        ArrayList<Integer> list= new ArrayList<>();
boolean checker[][]= new boolean[1001][1001];
for(int i=0; i<nums.length; i++){
    for(int j=0; j<nums[i].length; j++){
     checker[i][nums[i][j]]=true;
    }
}
for(int i=0; i<1001; i++ ){
    boolean check=true;
    for(int j=0; j<nums.length;  j++){
        if(checker[j][i]==false){
            check=false;
            break;
        }
    }
  if(check){
      list.add(i);
  }

}
Collections.sort(list);
return list;
    }
    }
