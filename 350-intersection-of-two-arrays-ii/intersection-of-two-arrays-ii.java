class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
    HashMap<Integer,Integer>map=new HashMap<>();
    ArrayList<Integer>arr=new ArrayList<>();
    for(int i:nums1){
        map.put(i,map.getOrDefault(i,0)+1);
    }   
    for(int i:nums2){
        if(map.getOrDefault(i,0)>0){
            arr.add(i);
               map.put(i,map.get(i)-1); 
        }}
        int ans[]=new int[arr.size()];
        for(int i=0;i<ans.length;i++){
            ans[i]=arr.get(i);
        }
    
    return ans;
    }
}