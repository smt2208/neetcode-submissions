class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                sb.append(c);
            }
        }
        
        int i = 0, j = sb.length() - 1;
        while (i < j) {
            char a = Character.toLowerCase(sb.charAt(i));
            char b = Character.toLowerCase(sb.charAt(j));
            if (a != b)
                return false;
            i++;
            j--;
        }
        return true;
    }
}