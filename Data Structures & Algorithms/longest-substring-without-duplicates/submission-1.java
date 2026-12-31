class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0){
            return 0;
        }
        if(s.length() == 1){
            return 1;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0, ans = 0;
        for(int right = 0; right < s.length(); ++right){
            while(map.containsKey(s.charAt(right))){
                map.remove(s.charAt(left));
                ++left;
            }
            map.put(s.charAt(right), 1);
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}
