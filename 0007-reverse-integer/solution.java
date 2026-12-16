class Solution {
    public int reverse(int x) {
        int a = x, rev = 0;
        a = Math.abs(a);
        while(a>0){
            if(x < 0 && 0-rev < Integer.MIN_VALUE / 10){
                return 0;
            }
            else if(rev > Integer.MAX_VALUE / 10) return 0;
            rev = (rev * 10) + (a%10);
            a/=10;
        }
        return (x < 0) ? 0 - rev : rev;
    }
}