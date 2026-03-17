class Solution {
    public double myPow(double x, int n) {

        long N = n;   // handle negative n

        if(N < 0){
            x = 1/x;
            N = -N;
        }

        double ans = 1;

      while(n>0)
{
if(N%2 == 1) ans = ans*x;  // if N is odd, multiply x to ans
x = x*x;  // square x
N = N/2;  // divide N by 2
}
        return ans;
    }
}