class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        //Monotonic decreasing Stack 
        // From top to bottom stack only has decreasing numbers

        //The stack contains the days for which we need to find the result.
        Stack<Integer> stack = new Stack<>();
        int n = temperatures.length;
        int[] result = new int[n]; //Init to zero
        for (int i = 0; i<n; i++) {
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                int popIdx = stack.pop();
                result[popIdx] = i-popIdx;
            }
            stack.push(i);
        }
        return result; 
    }
}
