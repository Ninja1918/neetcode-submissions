class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for(char c: t.toCharArray()){
            Integer occurance = map.get(c);
            if(occurance == null){
                return false;
            }
            if(occurance - 1 == 0){
                map.remove(c);
            } else{
                map.put(c, occurance - 1);
            }
        }
        if(!map.isEmpty()){
            return false;
        }
        return true;
    }
}
