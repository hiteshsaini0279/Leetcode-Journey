class Solution {
    public int maxDistinct(String s) {
        int n=s.length();
        // boolean checker[]=new boolean[26];
        HashSet<Character> set= new HashSet<>();
    //   int ans=0;  
      for(int i=0; i<n; i++ ){
        // String str=s.substring(i);
        // if(checker[s.charAt(i)-'a']==false){
        //     ans++;
        //   checker[s.charAt(i)-'a']=true;
        // }
        set.add(s.charAt(i));

      }
      return set.size();
    }
}