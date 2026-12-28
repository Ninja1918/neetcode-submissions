class Solution {
    public int[] productExceptSelf(int[] nums) {
           int[] lMulti = new int[nums.length];
           int[] rMulti = new int[nums.length];

           int lProd = 1;
           int rProd = 1;
           for(int i = 0 ; i < nums.length ; ++i){
            int rightPtr = (nums.length - 1) - i;
            lProd *= nums[i];
            rProd *= nums[rightPtr];
            lMulti[i] = lProd;
            rMulti[rightPtr] = rProd;
           }
           int [] ans = new int[nums.length];
           for(int i = 0 ; i < nums.length ; ++i){
            if(i == 0){
                ans[i] = rMulti[i + 1];
            } else if (i == nums.length - 1){
                ans[i] = lMulti[i - 1];
            } else {
                ans[i] = lMulti[i - 1] * rMulti[i + 1];
            }
           }
           return ans;
    }
}  
