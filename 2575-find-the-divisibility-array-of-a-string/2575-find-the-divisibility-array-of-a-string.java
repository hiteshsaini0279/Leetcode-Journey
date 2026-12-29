class Solution {
    public int[] divisibilityArray(String word, int m) {
        int n=word.length();
        int div[]=new int[n];
        long total=0;
        for(int i=0; i<n; i++){
            int val=word.charAt(i)-'0';
    total = (total * 10 + val) % m;
        if(total%m==0){
            div[i]=1;
        }else{
            div[i]=0;
        }
        }
        return div;
    }
}