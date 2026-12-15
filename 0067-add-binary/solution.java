class Solution {
    public String addBinary(String a, String b) {
        int i = a.length() - 1, j = b.length() - 1;
        char carry = '0';
        StringBuilder s = new StringBuilder();
        while(i>=0 || j>=0 || carry == '1'){
            char ch1 = (i>=0) ? a.charAt(i) : '0';
            char ch2 = (j>=0) ? b.charAt(j) : '0';
            if(ch1 == '1' && (ch1 == ch2)){
                if(carry == '1'){
                    s.append('1');
                    carry = '1';
                }
                else{
                    s.append('0');
                    carry = '1';
                }
            }
            else if(ch1 == '1' || ch2 == '1'){
                if(carry == '1'){
                    s.append('0');
                    carry = '1';
                }
                else{
                    s.append('1');
                }
            }
            else if(carry == '1'){
                s.append('1');
                carry = '0';
            }
            else s.append('0');
            --i;--j;
        }
        return s.reverse().toString();
    }
}