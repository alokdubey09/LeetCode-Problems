class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;
        
        for (int i = 1; i < n; i += 2) {
            char shiftedCh = (char) (chars[i - 1] + (chars[i] - '0'));
            chars[i] = shiftedCh;
        }
        
        return new String(chars);
    }
}