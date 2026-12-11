class Solution {
    public String makeGood(String s) {
        int n=s.length();
        HashSet<Character> set= new HashSet<>();
        for(char ch='a'; ch<='z'; ch++ ){
            set.add(ch);
        }
        Stack<Character> st= new Stack<>();
        for(int i=0; i<n; i++){
            char l=Character.toLowerCase(s.charAt(i));
            if(!set.contains(s.charAt(i))&& !st.isEmpty()&&l==st.peek()){
             st.pop();
            }else if(!st.isEmpty()&&!set.contains(st.peek())&&set.contains(s.charAt(i))&&Character.toLowerCase(st.peek())==s.charAt(i)){
  st.pop();
        }
            else{
                st.push(s.charAt(i));
            }
        }
        String ans="";
        while(!st.isEmpty()){
         char c=st.pop();
         ans+=c;
        }
        return  new StringBuilder(ans).reverse().toString();
    }
}