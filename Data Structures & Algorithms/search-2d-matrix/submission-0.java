class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        // Binary search to find the possible row
        int top = 0;
        int bottom = m - 1;

        while (top <= bottom) {
            int midRow = top + (bottom - top) / 2;

            int firstElement = matrix[midRow][0];
            int lastElement = matrix[midRow][n - 1];

            if (target < firstElement) {
                // Target must be in a row above
                bottom = midRow - 1;
            } 
            else if (target > lastElement) {
                // Target must be in a row below
                top = midRow + 1;
            } 
            else {
                // Target can be in this row
                return binarySearch(matrix[midRow], target);
            }
        }

        return false;
    }

    private boolean binarySearch(int[] row, int target) {
        int left = 0;
        int right = row.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (row[mid] == target) {
                return true;
            } 
            else if (row[mid] < target) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }

        return false;
    }
}