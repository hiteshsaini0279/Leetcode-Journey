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
    public boolean checkInclusion(String s1, String s2) {
        int n=s1.length();
        int l=s2.length();
        List<Integer> ans= new ArrayList<>();
        for(int i=0; i<=l-n; i++){
            String str=s2.substring(i,i+n);
            if(check(str,s1)){
               return true;
            }
        }
        return false;
    }
}