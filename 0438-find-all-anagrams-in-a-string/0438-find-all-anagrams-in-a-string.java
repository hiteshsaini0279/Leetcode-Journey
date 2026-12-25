class Solution {
    public static  boolean check(String s1, String s2){
        int freq[]= new int[26];
        int freq2[]= new int[26];
        for(int i=0; i<s1.length(); i++){
        freq[s1.charAt(i)-'a']++;
        freq2[s2.charAt(i)-'a']++;
        }
        return Arrays.equals(freq,freq2);
    }
    public List<Integer> findAnagrams(String s, String p) {
        int n=s.length();
        int l=p.length();
        List<Integer> ans= new ArrayList<>();
        for(int i=0; i<=n-l; i++){
            String str=s.substring(i,i+l);
            if(check(str,p)){
                ans.add(i);
            }
        }
        return ans;
    }
}