class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        boolean  carryWeight[]= new boolean[(n*n)+1];
        for(int i=0; i<=(n*n); i++ ){
         if(i*w<=maxWeight){
            carryWeight[i]=true;
         }
        }
        int ans=0;
        for(int i=0; i<carryWeight.length; i++){
            if(carryWeight[i]==true){
                ans=i;
            }
        }
        return ans;
    }
}