class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; ++i) {
            int occur = map.getOrDefault(nums[i], 0);
            map.put(nums[i], occur + 1);
        }
        List<Integer>[] bucket = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int number = entry.getKey();
            int freq = entry.getValue();
            if (bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(number);
        }
        int[] ans = new int[k];
        int ansItr = 0;
        for (int i = nums.length; i > 0; --i) {
            if (bucket[i] == null) {
                continue;
            }
            for (int number : bucket[i]) {
                if (ansItr < k) {
                    ans[ansItr] = number;
                    ansItr += 1;
                }
                else {
                    return ans;
                }
            }
        }
        return ans;
    }
}
