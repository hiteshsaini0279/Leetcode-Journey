class Solution {
    public int numSub(String s) {
        int n=s.length();
        long ans=0;
        long count=0;
        for(int i=0; i<n; i++){
      if(s.charAt(i)-'0'==1){
        count++;
      }else{
        long subString=(count*(count+1))/2;
        ans+=subString;
        count=0;
      }
        }
  if(s.charAt(n-1)=='1'){
          long subString=(count*(count+1))/2;
        ans+=subString;
  }
int mod = 1_000_000_007;
int sol = (int)(ans % mod);
       return sol;
    }
}