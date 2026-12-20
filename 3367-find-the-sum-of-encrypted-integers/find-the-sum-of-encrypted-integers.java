class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int sum=0;
      for(int i=0;i<nums.length;i++){
        int count=0;
        
        int max=0;
        int n=nums[i];
        while(n>0){
            int digit=n%10;
            max=Math.max(max,digit);
            count++;
            n=n/10;
        }
        int enc=0;
        while(count>0){
            enc=enc*10+max;
            count--;
        }
        sum=sum+enc;
      }  
      return sum;
    }
}