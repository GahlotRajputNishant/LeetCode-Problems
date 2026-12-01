class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab=lcm(a, b), ac=lcm(a, c), bc=lcm(b, c), abc=lcm(ab, c);
        LongUnaryOperator count=x -> x/a+x/b+x/c-x/ab-x/bc-x/ac+x/abc;
        long low=0, high=(long) n*Math.min(a, Math.min(b, c));
        while(low<high){
            long mid=(low+high)/2;
            if(count.applyAsLong(mid)<n){
                low=mid+1;
            }
            else high=mid;
        }
        return (int) low;
    }
    private long gcd(long x, long y){
        return y==0?x:gcd(y, x%y);
    }
    private long lcm(long x, long y){
        return x/gcd(x, y)*y;
    }
}