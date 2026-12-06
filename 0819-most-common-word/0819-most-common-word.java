
import java.util.*;
class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        paragraph = paragraph.replaceAll("[^a-zA-Z ]", " ");
        String ans="";
        HashSet<String> set= new HashSet<>();
        for(int i=0; i<banned.length; i++){
            set.add(banned[i].toLowerCase());
        }
        StringTokenizer st= new StringTokenizer(paragraph);
        HashMap<String, Integer> map = new HashMap<>();
        while(st.hasMoreTokens()){
           String word = st.nextToken().toLowerCase();
            if(map.containsKey(word)){
                map.put(word,map.get(word)+1);
            }else{
                map.put(word,1);
            }
        }
        int max=0;
for(String w:map.keySet()){
    if(!set.contains(w)&& max<map.get(w)){
        ans=w;
        max=map.get(w);
    }
}
return ans;
    }
}