class Solution {
    public boolean isPalindrome(String s) {
        // Pointer at the beginning of the string
        int left = 0;
        // Pointer at the end of the string
        int right = s.length() - 1;
        
        while (left < right) {
            // Find the next valid alphanumeric character from the left
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // Find the next valid alphanumeric character from the right
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            
            // Convert both valid characters to lowercase and compare them
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            
            // Move pointers inward
            left++;
            right--;
        }
        
        return true;
    }
}
