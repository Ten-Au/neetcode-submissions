class Solution {
    public boolean isPalindrome(String s) {
        int fp = 0;
        int lp = s.length()-1;

        while (fp < lp) {
            while (fp < lp && !Character.isLetterOrDigit(s.charAt(fp))) {
                fp++;
            }
            while (lp > fp && !Character.isLetterOrDigit(s.charAt(lp))) {
                lp--;
            }
            if (Character.toLowerCase(s.charAt(fp)) != Character.toLowerCase(s.charAt(lp))) {
                return false;
            }
            fp++; lp--;
        }
        return true;
    }

    public boolean alphaNum(char c) {
        return (c >= 'A' && c <= 'Z' ||
                c >= 'a' && c <= 'z' ||
                c >= '0' && c <= '9');
    }
}
