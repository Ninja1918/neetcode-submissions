class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.length; ++i) {
            String alphabetArr = buildAlphabetString(strs[i]);
            List<String> mapVal = map.getOrDefault(alphabetArr, new ArrayList<>());
            mapVal.add(strs[i]);
            map.put(alphabetArr, mapVal);
        }
        return new ArrayList(map.values());
    }
    private String buildAlphabetString(String str) {
        int[] alp = new int[26];
        for (int i = 0; i < 26; ++i) {
            alp[i] = 0;
        }
        for (char c : str.toCharArray()) {
            int posi = c - 'a';
            alp[posi] += 1;
        }


        return Arrays.toString(alp);
    }
}
