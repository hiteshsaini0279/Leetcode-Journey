class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        int l=edges[0].length;
        int a=edges[0][0];
        int b=edges[0][1];
        int count=0;
        int count1=0;
        for(int i=0; i<n; i++){
            for(int j=0; j<l; j++){
                if(edges[i][j]==a){
                    count++;
                }else if(edges[i][j]==b){
                    count1++;
                }
            }
        }
        if(count==n){
            return a;
        }
        return b;
    }
}