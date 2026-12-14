class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] ans = {0, 0};
        for(int i = 0 ;i < nums.length ; ++i){
            int number = nums[i];
            map.put(target - number, i);
        }
        for(int i = 0 ;i < nums.length ; ++i){
            int number = nums[i];
            if(map.get(number) != null && map.get(number) != i){
                int secIndex = map.get(number);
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
