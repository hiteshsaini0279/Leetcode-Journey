class Solution {
    public static int forward(int arr[], int idx, int k){
        int total=0;
        int count=0;
        for(int i=idx+1; i<arr.length; i++){
if(count>=k){
    break;
}else{
    total+=arr[i];
    count++;
}
        }
        for(int i=0; i<arr.length; i++){
            if(count>=k){
    break;
}else{
    total+=arr[i];
    count++;
}
        }
        return total;
    }
    public static int previous(int arr[], int idx, int k){
        int total=0;
        int count=0;
for(int i =idx-1; i>=0; i--){
if(count>=k){
    break;
}else{
    total+=arr[i];
    count++;
}
        }

for (int i=arr.length-1; i>=0; i--){
if(count>=k){
    break;
}else{
    total+=arr[i];
    count++;
}
}
return total;
    }
    public int[] decrypt(int[] code, int k) {
        int res[]= new int[code.length];
   
     for(int i=0; i<code.length; i++){
     if(k>0){
        res[i]=forward(code,i,k);
     }else if(k<0){
        res[i]=previous(code,i,Math.abs(k));
     }else{
        return res;
     }
     }
      return res;
    }
}