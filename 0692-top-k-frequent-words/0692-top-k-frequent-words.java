class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        int n=words.length;
        List<String> ans= new ArrayList<>();
        HashMap<String,Integer> map= new HashMap<>();
        for(int i=0; i<n; i++){
            if(!map.containsKey(words[i])){
                map.put(words[i],1);
            }else{
   map.put(words[i],map.get(words[i])+1);
            }
        }
        for(int i=0; i<k; i++){
            int max=0;
            String s="";
            for(String key:map.keySet()){
              if (!ans.contains(key) && 
   (map.get(key) > max || 
   (map.get(key) == max && key.compareTo(s) < 0))) {

    max = map.get(key);
    s = key;
}
            }
            ans.add(s);
        }
        
        return  ans;
    }
}