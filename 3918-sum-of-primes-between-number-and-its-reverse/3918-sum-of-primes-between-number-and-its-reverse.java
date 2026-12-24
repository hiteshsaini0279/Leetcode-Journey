class Solution {
    public static boolean isPrime(int num){
        if(num==1){
            return false;
        }
        if(num==2){
            return true;
        }
        for(int i=2; i<=Math.sqrt(num); i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
    public static String rev(String s){
        String ans="";
        for(int i=s.length()-1; i>=0; i--){
            ans+=s.charAt(i);
        }
        return ans;
    }
    public int sumOfPrimesInRange(int n) {
        int first=n;
        int second=Integer.parseInt(rev(String.valueOf(n)));
        int min=Math.min(first, second);
      int max=Math.max(first, second);
      int ans=0;
      for(int i=min; i<=max; i++){
     if(isPrime(i)){
        ans+=i;
     }
      }
      return ans;
    }
}