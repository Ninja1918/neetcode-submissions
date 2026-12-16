class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i : nums){
            int occur = map.getOrDefault(i, 0);
            ++occur;
            map.put(i, occur);
        }

        List<Integer>[] buckets = new List[nums.length + 1];

        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            int number = entry.getKey();
            int freq = entry.getValue();

            if(buckets[freq] == null){
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(number);
        }
        int[] ans = new int[k];
        int itr = 0;
        for(int i = nums.length ; i >= 0 ; --i){
            if(buckets[i] == null){
                continue;
            }
            for (int fNum : buckets[i]){
                if(itr >= k){
                    return ans;
                }
                ans[itr] = fNum;
                ++itr;
            }
        }
        return ans;
    }
}
