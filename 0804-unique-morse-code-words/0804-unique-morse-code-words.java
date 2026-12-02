class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        HashSet<String> ans=new HashSet<>();
       String[] morse = {
    ".-", "-...", "-.-.", "-..", ".", "..-.", "--.",
    "....", "..", ".---", "-.-", ".-..", "--", "-.",
    "---", ".--.", "--.-", ".-.", "...", "-", "..-",
    "...-", ".--", "-..-", "-.--", "--.."
};
for(int i=0; i<words.length; i++){
    String s="";
    for(int j=0; j<words[i].length(); j++){
 s+=morse[words[i].charAt(j)-'a'];
    }
    ans.add(s);
}
return ans.size();
    }
}