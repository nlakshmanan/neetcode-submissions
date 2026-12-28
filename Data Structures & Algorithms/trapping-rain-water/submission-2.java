class Solution {
    public int trap(int[] height) {
        
        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        int area = 0;

        int max = height[0];
        for (int i = 1; i < n; i++) {
            max = Integer.max(max, height[i-1]);
            leftMax[i] = max;
        }

        max = height[n-1];
        for (int i = n-2; i >= 0; i--) {
            max = Integer.max(max, height[i+1]);
            rightMax[i] = max;
        }

        for (int i = 1; i < n; i++) {
            
            if (Integer.min(leftMax[i], rightMax[i]) - height[i] > 0) {
            area += Integer.min(leftMax[i], rightMax[i]) - height[i];
            }
        }
        

        return area;
    }
}
