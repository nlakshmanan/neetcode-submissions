class Solution {
    public int largestRectangleArea(int[] heights) {
        
        //can this bar be extended further?
        //[7,1,7,2,2,4]
        /*
        0,7
        -,1
        */
        
        Stack<Integer[]> stack = new Stack<>(); //Stack has a Pair (index, height)
        int n = heights.length;
        int maxArea = 0;
        for (int i=0; i<heights.length; i++) {
            int start = i;
            while(!stack.isEmpty() && stack.peek()[1] >= heights[i] ) {
                 Integer[] temp  = stack.pop();
                 start = temp[0];
                 int width = i - temp[0];
                 maxArea = Integer.max(width * temp[1], maxArea); 
            }
            Integer[] newElement = new Integer[2];
            newElement[0] = start;
            newElement[1] = heights[i];
            stack.push(newElement);
        }
            while(!stack.isEmpty()) {
                Integer[] temp  = stack.pop();
                int width = n - temp[0];
                maxArea = Integer.max(width * temp[1], maxArea); 
            }
        return maxArea;
    }
}
