class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int l = 0, r = rows * cols - 1;
        while (l <= r) {
            int m = l + (r - l) / 2;
            int val = matrix[m / cols][m % cols];
            if (val == target) {
                return true;
            } else if (val < target) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return false;
    }
}
