class Solution {
    public int search(int[] nums, int target) {
        int lItr = 0;
        int rItr = nums.length - 1;
        if(nums.length == 1){
            if(nums[0] == target){
                return 0;
            } else {
                return -1;
            }
        }
        while((rItr - lItr) / 2 != 0){
            int midItr = (lItr + rItr) / 2;
            if(nums[midItr] > target){
                rItr = midItr;
            } else if(nums[midItr] < target){
                lItr = midItr;
            } else {
                return midItr;
            }
        }
        if(nums[lItr] == target){
            return lItr;
        }
        if(nums[rItr] == target){
            return rItr;
        }
        return -1;
    }
}
