class Solution {
    public boolean checkDivisibility(int n) {
        int temp=n;
        int sum=0;
        int prd=1;
        while(n>0){
            int digit=n%10;
            sum=sum+digit;
            prd=prd*digit;
            n=n/10;
        }
        int result=sum+prd;
        if(temp%result==0){
            return true;
        }
        else{
            return false;
        }
    }
}