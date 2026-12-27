class Solution {
    public long[] sumOfThree(long num) {
       long ans[]= new long[3];
long x=num/3;

ans[0]=x-1;
ans[1]=x;
ans[2]=x+1;
       if(ans[0]+ans[1]+ans[2]!=num){
        return new long[0];
       }
       return ans; 
    }
}