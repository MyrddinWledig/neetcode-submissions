class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l = 0, h = matrix.length-1;
        while(l <= h)
        {
            int m = l + (h - l)/2;
            if(target < matrix[m][0])
            {
                h = m - 1;
            }
            else if(target > matrix[m][matrix[m].length-1])
            {
                l = m + 1;
            }
            else
            {
                if(Arrays.binarySearch(matrix[m], target) >= 0)
                {
                    return true;
                }
                break;
            }
        }
        return false;
    }
}
