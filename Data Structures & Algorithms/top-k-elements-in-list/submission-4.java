class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map  = new HashMap<>();
        for(int i : nums){
            int freq = map.getOrDefault(i, 0);
            map.put(i, freq + 1);
        }

        List<Integer>[] bucket = new List[nums.length + 1];
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            int number = entry.getKey();
            int freq = entry.getValue();
            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(number);
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = bucket.length - 1 ; i >= 0 ; --i){
            List<Integer> freqNums = bucket[i];
            if(freqNums == null){
                continue;
            }
            for(Integer num : freqNums){
                if(ans.size() >= k){
                    //return int array here.
                    return ans.stream().mapToInt(n->n).toArray();
                }
                ans.add(num);
            }
        }
        return ans.stream().mapToInt(i->i).toArray();
    }
}
