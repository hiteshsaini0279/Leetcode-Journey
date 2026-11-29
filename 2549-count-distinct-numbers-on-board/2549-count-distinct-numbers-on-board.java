class Solution {
    public int distinctIntegers(int n) {
        HashSet<Integer> set= new HashSet<>();
set.add(n);
        for(int i=n; i>=0; i--){
            for(int j=1; j<i; j++){
 if(i%j==1){
    set.add(j);
 }
            }
        }
        return set.size();
    }
}