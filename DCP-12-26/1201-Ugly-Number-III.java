class Solution {
    long gcd(long a,long b){
        if(b==0){
            return a;
        }
        else{
            return gcd(b,a%b);
        }
    }
    long lcm(long a,long b){
        return a/gcd(a,b)*b;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A=a,B=b,C=c;
        long ab=lcm(A,B),ac=lcm(A,C),bc=lcm(B,C);
        long abc=lcm(ab,C);
        long l=1,h=2000000000L;
        while(l<h){
            long mid=l+(h-l)/2;
            long ci=mid/A+mid/B+mid/C+mid/abc-mid/ab-mid/bc-mid/ac;
            if(ci>=n){
                h=mid;
            }
            else{
                l=mid+1;
            }
        }
        return (int)l;
    }
}