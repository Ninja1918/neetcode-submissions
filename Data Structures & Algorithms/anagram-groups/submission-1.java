class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(String currentString : strs){
            int[] strChars = new int[26];
            for(int i = 0 ; i < 26 ; ++i){
                strChars[i] = 0;
            }
            for(char c : currentString.toCharArray()){
                strChars[c - 'a'] += 1;
            }
            String intString = Arrays.toString(strChars);
            List<String> currentArr = map.getOrDefault(intString, new ArrayList<>());
            currentArr.add(currentString);
            map.put(intString, currentArr);
        }
        return new ArrayList<>(map.values());
    }
}
