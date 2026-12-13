class Solution {
    public int[] numberOfLines(int[] widths, String s) {
       int n=s.length();
       ArrayList<Integer> list= new ArrayList<>();
int start=0;
int count=0;
       while(count<n){
        int total=0;
        for(int j=start; j<n; j++){
            int pixel=widths[s.charAt(j)-'a'];
            if(total+pixel<=100){
                total+=pixel;
                count++;
            }else{
         start=j;
         break;
            }
        }
        list.add(total);
       }
       int result[]= new int[2];
       result[0]=list.size();
       result[1]=list.get(list.size()-1);
       return result;
    }
}