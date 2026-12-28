class Solution {
    public int trap(int[] height) {
        
        int n = height.length;
        int[] rightMax = new int[n];
        rightMax[n-1] = Integer.MIN_VALUE;
        for (int i=n-2; i>=0; i--) {
            rightMax[i] = Integer.max(rightMax[i+1], height[i+1]);
        }
        int[] leftMax = new int[n];
        leftMax[0] = Integer.MIN_VALUE;
        for (int i=1; i<n; i++) {
            leftMax[i] = Integer.max(leftMax[i-1], height[i-1]);
        }
        int vol = 0;
        for (int i=1; i<n-1; i++) {
            if (height[i] < Integer.min(rightMax[i],leftMax[i])) {
                vol += Integer.min(rightMax[i],leftMax[i]) - height[i];
            }
        }

        return vol;
    }
}
