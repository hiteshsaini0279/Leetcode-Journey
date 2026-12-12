class Solution {
    public int maximumValue(String[] strs) {
        int ans=0;
        int n=strs.length;
        HashSet<Character> set= new HashSet<>();
        for(char ch='a'; ch<='z'; ch++){
            set.add(ch);
        }
        for(int i=0; i<n; i++){
            String s=strs[i]; 
             boolean check=false;
            for(int j=0; j<s.length(); j++){
           if(set.contains(s.charAt(j))){
            check=true;
            break;
           }
            }
            if(check==true){
                ans=Math.max(ans,s.length());
            }else{
                int val=Integer.parseInt(s);
                ans=Math.max(ans,val);
            }
        }
        return ans;
    }
}