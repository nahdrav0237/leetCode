class Solution {
    public String replaceDigits(String s) {
        char[] ans = s.toCharArray();
        for(int i = 0 ; i < s.length()-1 ; i+=2){
            char ch = (char)((int)('a') + (ans[i]-'a') + (ans[i+1]-'0'));
            ans[i+1] = ch;
        }
        return new String(ans);
    }
}