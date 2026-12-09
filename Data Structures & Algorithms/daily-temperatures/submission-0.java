
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // Stores indices

        for (int currDay = 0; currDay < n; currDay++) {
            int currTemp = temperatures[currDay];

            // Resolve all previous cooler days waiting on the stack
            while (!stack.isEmpty() && currTemp > temperatures[stack.peek()]) {
                int prevDay = stack.pop();
                answer[prevDay] = currDay - prevDay;
            }

            stack.push(currDay);
        }

        // Remaining indices in the stack never found a warmer day;
        // their entries in `answer` stay 0 by default.
        return answer;
    }
}