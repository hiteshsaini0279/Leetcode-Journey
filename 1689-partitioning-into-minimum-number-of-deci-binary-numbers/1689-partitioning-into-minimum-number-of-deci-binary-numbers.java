class Solution {
    public int minPartitions(String n) {
        int l=n.length();
int ans=0;
           for(int i=0; i<l; i++){
            int val=n.charAt(i)-'0';
            ans=Math.max(ans,val);
           }
           return ans;
    }
}