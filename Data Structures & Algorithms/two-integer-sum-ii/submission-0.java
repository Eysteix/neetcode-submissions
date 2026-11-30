class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            
            if (sum > target) {
                right--; // Sum is too large, move the right pointer left
            } else if (sum < target) {
                left++;  // Sum is too small, move the left pointer right
            } else {
                // Problem requires 1-based indices
                return new int[]{left + 1, right + 1};
            }
        }
        
        // Fallback return required by Java compiler
        return new int[]{-1, -1};
    }
}