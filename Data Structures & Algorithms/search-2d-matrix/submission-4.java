class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rowLen = matrix[0].length;
        int i = 0;
        // while (i < matrix.length && matrix[i][rowLen - 1] < target){
        //     ++i;
        // }
        int upPtr = 0;
        int boPtr = matrix.length - 1;
        while(upPtr <= boPtr){
            int midPtr = upPtr + (boPtr - upPtr)/2;
            if(matrix[midPtr][rowLen - 1] < target){
                //move upPtr to mid
                upPtr = midPtr + 1;
            } else if (matrix[midPtr][0] > target) {
                //move boPtr to mid
                boPtr = midPtr - 1;
            } else {
                i = midPtr;
                break;
            }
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
