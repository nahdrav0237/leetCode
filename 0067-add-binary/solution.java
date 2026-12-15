class Solution {
    public String addBinary(String a, String b) {
        StringBuilder ans = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1;
        int c = 0;
        while(i>=0 || j>=0){
            int m = (i>=0) ? a.charAt(i--) - '0' : 0;
            int n = (j>=0) ? b.charAt(j--) - '0' : 0;
            int total = m+n+c;
            switch(total){
                case 3 : ans.append(1);
                c = 1;
                break;
                case 2 : ans.append(0);
                c = 1;
                break;
                case 1 : ans.append(1);
                c = 0;
                break;
                case 0 : ans.append(0);
                break;
            }
        }
        if(c>0) ans.append(1);
        return ans.reverse().toString();
    }
}