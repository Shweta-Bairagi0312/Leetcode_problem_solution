class Solution {
    public int reverse(int x) {
      int res = 0;
      while(x>0){
        int rem = x%10;
        res = res*10+rem;
        x /= 10;

      }
       return res;
        

    }
}
