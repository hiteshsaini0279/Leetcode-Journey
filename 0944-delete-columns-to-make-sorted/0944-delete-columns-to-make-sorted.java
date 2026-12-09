class Solution {
    public static  boolean iSSorted(String s){
        ArrayList<Character> list= new ArrayList<>();
        ArrayList<Character> list1= new ArrayList<>();
        for(int i=0; i<s.length(); i++){
           list.add(s.charAt(i));
            list1.add(s.charAt(i));
        }
    Collections.sort(list1);
 
return list.equals(list1);
    }
    public int minDeletionSize(String[] strs) {
        int ans=0;
        int n=strs.length;
        int l=strs[0].length();

        for(int i =0; i<l; i++){
            String s="";
            for(int j=0; j<n; j++){
         s+=strs[j].charAt(i);
            }
            if(iSSorted(s)){
                ans++;
            }
        }
        return l-ans;
    }
}