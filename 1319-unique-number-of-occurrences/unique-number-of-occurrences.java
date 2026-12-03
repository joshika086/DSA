class Solution {
    public boolean uniqueOccurrences(int[] arr) {
     HashMap<Integer,Integer>map=new HashMap<>();
     for(int num:arr){
        map.put(num, map.getOrDefault(num, 0) + 1);
     }   
     HashSet<Integer>num=new HashSet<>();
     for(int n:map.keySet()){
        if(num.contains(map.get(n))){
            return false;
        }
   num.add(map.get(n));
     }
     return true;
    }
}