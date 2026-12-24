class Solution {
    public boolean isPalindrome(String s) {
        char[] chars = s.toCharArray();
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            if (Character.isLetterOrDigit(chars[i])) {
                break;
            }
            ++i;
        }
        while (i < j) {
            if (Character.isLetterOrDigit(chars[j])) {
                break;
            }
            --j;
        }
        if (i >= j) {
            return true;
        }
        while (i < j) {
            if (Character.toLowerCase(chars[i]) != Character.toLowerCase(chars[j])) {
                return false;
            }
            ++i;
            --j;
            while (i < j) {
                if (Character.isLetterOrDigit(chars[i])) {
                    break;
                }
                ++i;
            }
            while (i < j) {
                if (Character.isLetterOrDigit(chars[j])) {
                    break;
                }
                --j;
            }
        }
        return true;
    }
}
