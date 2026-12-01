class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer>s=new HashSet<>();
        HashSet<Integer>m=new HashSet<>();
        for(int n:nums1){
            s.add(n);
        }
        for(int n:nums2){
            m.add(n);
        }
        s.retainAll(m);
        int arr[]=new int[s.size()];
        int i=0;
        for(int n:s){
            arr[i]=n;
            i++;
        }
        return arr;
    }
}