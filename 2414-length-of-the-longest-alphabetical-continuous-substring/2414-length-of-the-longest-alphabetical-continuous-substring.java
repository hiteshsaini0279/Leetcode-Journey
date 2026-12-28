class Solution {

    public int longestContinuousSubstring(String s) {
        int n=s.length();
        int ans=0;
        int count=1;
        for(int i=0; i+1<n; i++){
            if(s.charAt(i+1)-s.charAt(i)==1){
                count++;
                ans=Math.max(ans,count);
            }else{
                count=1;
            }
        }
ans=Math.max(ans,count);
       return ans;
    }
}