class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n=image.length;
        for(int i=0; i<n; i++){
            ArrayList<Integer> list= new ArrayList<>();
            for(int j=0; j<n; j++){
                list.add(image[i][j]);
            }
           Collections.reverse(list);
           for(int j=0; j<list.size(); j++){
            if(list.get(j)==0){
                image[i][j]=1;
            }else{
                image[i][j]=0; 
            }
           } 
        }
        return image;
    }
}