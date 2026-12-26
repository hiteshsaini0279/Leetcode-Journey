class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        String bulb[]= new String[101];
        List<Integer> ans= new ArrayList<>();
        for(int i=0; i< bulb.length; i++){
            bulb[i]="off";
        }
        for(int i=0; i<bulbs.size(); i++){
            if(bulb[bulbs.get(i)]=="off"){
             bulb[bulbs.get(i)]="on";   
            }else{
                bulb[bulbs.get(i)]="off"; 
            }
        }
     for(int i=0; i< bulb.length; i++){
            if(bulb[i]=="on"){
                ans.add(i);
            }
        }
        return ans;
    }
}