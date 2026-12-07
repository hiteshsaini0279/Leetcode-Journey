class Solution {
    public int minBitFlips(int start, int goal) {
      String s=  Integer.toBinaryString(start);
       String s1=  Integer.toBinaryString(goal);
       if(s1.length()>s.length()){
        int diff=s1.length()-s.length();
        String add="";
        int count=0;
        while(count<diff){
            add+='0';
            count++;
        }
        s=add+s;
       }else{
         int diff=s.length()-s1.length();
        String add="";
        int count=0;
        while(count<diff){
            add+='0';
            count++;
        }
        s1=add+s1;
       } 
       int ans=0;
 for(int i =0; i<s.length(); i++){
    if(s.charAt(i)!=s1.charAt(i)){
        ans++;
    }
 } 
 return ans;
    }
}