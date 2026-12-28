class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> ans = new HashSet<>();
        Arrays.sort(nums);
        for(int i = 0 ; i < nums.length ; ++i){
            int n2C = nums[i];
            int j = i + 1;
            int k = nums.length - 1;
            while(j < k){
                if(nums[j] + nums[k] > -n2C){
                    --k;
                }
                else if(nums[j] + nums[k] < -n2C){
                    ++j;
                } else {
                    List<Integer> toPush = new ArrayList<>(List.of(nums[k], nums[j], n2C));
                    toPush.sort(null);
                    ans.add(toPush);
                    ++j;
                    --k;
                }
            }
        }
        return new ArrayList<>(ans);
    }
}
