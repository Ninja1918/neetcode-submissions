class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rowLen = matrix[0].length;
        int i = 0;
        while (i < matrix.length && matrix[i][rowLen - 1] < target){
            ++i;
        }
        if(i >= matrix.length){
            return false;
        }
        int leftPtr = 0;
        int rightPtr = rowLen - 1;
        while(leftPtr <= rightPtr){
            int midPtr = leftPtr + (rightPtr - leftPtr) /2;
            if(matrix[i][midPtr] > target){
                rightPtr = midPtr - 1;
            } else if(matrix[i][midPtr] < target){
                leftPtr = midPtr + 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
