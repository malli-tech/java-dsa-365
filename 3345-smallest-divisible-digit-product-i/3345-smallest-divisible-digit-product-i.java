class Solution {
    public int smallestNumber(int num, int t) {
       
        while(true){
             int m=1;
        int n=num;
        while(n!=0){
           int r=n%10;
            n=n/10;
            m*=r;
        }
         if(m % t == 0) {
                return num;
            }
            num++;
        }
    }
}