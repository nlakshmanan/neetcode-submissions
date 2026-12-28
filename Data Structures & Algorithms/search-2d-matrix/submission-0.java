class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int totalRows = matrix.length, totalCols = matrix[0].length;
        int l = 0, r = totalRows * totalCols - 1;

        while (l <= r) {
            int mid = l + (r-l)/2;
            int r_id = mid / totalCols;
            int c_id = mid - (r_id * totalCols);
            System.out.println("Searching at mid = " + mid + " value = " + matrix[r_id][c_id]);
            if (matrix[r_id][c_id] == target) {
                return true;
            } else if (matrix[r_id][c_id] > target) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return false;
    }
}
