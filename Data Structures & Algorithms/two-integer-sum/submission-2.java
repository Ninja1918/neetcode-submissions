class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] ans = {0, 0};
        for(int i = 0 ;i < nums.length ; ++i){
            map.put(nums[i], i);
        }
        for(int i = 0 ;i < nums.length ; ++i){
            int diff = target - nums[i];
            if(map.get(diff) != null && map.get(diff) != i){
                int secIndex = map.get(diff);
                if(i < secIndex){
                    ans[0] = i;
                    ans[1] = secIndex;
                    break;
                }
                else{
                    ans[1] = i;
                    ans[0] = secIndex;
                    break;
                }
            }
        }
        return ans;
    }
}
