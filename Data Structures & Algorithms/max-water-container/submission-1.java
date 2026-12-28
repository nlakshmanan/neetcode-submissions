class Solution {
    public int maxArea(int[] heights) {

        int n = heights.length;
        int l = 0, r = n - 1;
        int ans = 0;
        while ( l < r) {
            int height = Integer.min(heights[l], heights[r]);
            int width = r - l;
            int area = height * width;
            ans = Integer.max(ans, area);
            if (heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }
        return ans;
    }
}
