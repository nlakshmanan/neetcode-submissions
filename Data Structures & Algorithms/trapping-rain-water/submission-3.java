class Solution {
    public int trap(int[] height) {
        
        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        int area = 0;

        //IMPORTANT - Get the left and right max including the height i, itself
        //Otherwise you would have to do this - if (areaCal < 0) -> add to area
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Integer.max(leftMax[i - 1], height[i]);
        }
        rightMax[n-1] = height[n-1];
        for (int i = n-2; i >= 0; i--) {
            rightMax[i] = Integer.max(rightMax[i+1], height[i]);
        }

        for (int i = 1; i < n; i++) {
            area += Integer.min(leftMax[i], rightMax[i]) - height[i];
        }
        

        return area;
    }
}
