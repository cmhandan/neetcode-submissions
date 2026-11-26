class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        int n = s.length();
        int left = 0, right = n-1;
        while (left < right) {
            char lC = s.charAt(left);
            char rC = s.charAt(right);

            if (!Character.isLetterOrDigit(lC)) {
                left++;
                continue;
            }
             if (!Character.isLetterOrDigit(rC)) {
                right--;
                continue;
            }

            if (lC != rC ) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
