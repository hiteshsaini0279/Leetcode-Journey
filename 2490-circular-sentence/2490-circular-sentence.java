import java.util.*;
class Solution {
    public boolean isCircularSentence(String sentence) {
        StringTokenizer st= new StringTokenizer(sentence);
        ArrayList<String> list= new ArrayList<>();
        while(st.hasMoreTokens()){
            String s=st.nextToken();
            list.add(s);
        } 
        for(int i=0; i+1<list.size(); i++){
            if(list.get(i).charAt(list.get(i).length()-1)!=list.get(i+1).charAt(0)){
                return false;
            }
        }
        if(list.get(list.size()-1).charAt(list.get(list.size()-1).length()-1)!=list.get(0).charAt(0)){
            return false;
        }
        return true;
    }
}