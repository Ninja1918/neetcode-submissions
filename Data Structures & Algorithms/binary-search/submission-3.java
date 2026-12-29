class Solution {
    public int search(int[] nums, int target) {
        int lItr = 0;
        int rItr = nums.length - 1;
        while(lItr <= rItr){
            int midItr = (lItr + rItr) / 2;
            if(nums[midItr] > target){
                rItr = midItr - 1;
            } else if(nums[midItr] < target){
                lItr = midItr + 1;
            } else {
                return midItr;
            }
        }
        // if(lItr < nums.length && nums[lItr] == target){
        //     return lItr;
        // }
        // if(rItr > 0 && nums[rItr] == target){
        //     return rItr;
        // }
        return -1;
    }
}
