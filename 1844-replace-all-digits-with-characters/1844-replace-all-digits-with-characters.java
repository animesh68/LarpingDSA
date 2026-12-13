class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);
        for(int i=1;i<n;i++){
            if(s.charAt(i) >= '0' && s.charAt(i) <= '9'){
                int x = s.charAt(i) - '0';
                sb.setCharAt(i,(char)((int)s.charAt(i-1)+x));
            }                                                                       
        }
        return sb.toString();
    }
}