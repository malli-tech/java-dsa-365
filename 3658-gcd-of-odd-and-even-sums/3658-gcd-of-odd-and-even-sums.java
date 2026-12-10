class Solution {
   static int gcd(int a, int b) {
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}
    public int gcdOfOddEvenSums(int n) {
        int count=0;
        int e=0;
        int odd=0;
        for(int i=1;i<=2*n;i++){
          if(i%2==0){
            e+=i;
          }
          else{
            odd+=i;
          }
        }
     
        return gcd(e,odd);
}
}