class Solution {
    public int reverse(int x) {
        long num = 0;
        int a = x;
        if(a<0) a=0-x;
        while(a>0){
            num =((num*10)+(a%10));
            a/=10;
        }
        if(x<0){
            if((0-num)<Integer.MIN_VALUE) return 0;
            else return (int)(0-num);
        }
        else{
            if(num > Integer.MAX_VALUE) return 0;
            else return (int)num;
        }
    }
}