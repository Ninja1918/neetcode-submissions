class Solution {

    public String encode(List<String> strs) {
        String encode = new String("");
        for(String s : strs){
            encode += s.length() + "#" + s;
        }
        return encode;
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        int itr = 0;
        int actStrItr = -1;
        String buffer = new String("");
        Boolean isActualStr = false;
        while(itr < str.length()){
            if(isActualStr){
                while(itr < actStrItr){
                    buffer += str.charAt(itr);
                    ++itr;
                }
                ans.add(buffer);
                actStrItr = -1;
                isActualStr = !isActualStr;
                buffer = new String("");
            }
            else{
                if(str.charAt(itr) == '#'){
                    isActualStr = !isActualStr;
                    int j = Integer.parseInt(buffer);
                    actStrItr = itr + j + 1;
                    buffer = new String("");
                } else {
                    buffer += str.charAt(itr);
                }
                ++itr;
            }
        }
        if(isActualStr){
            ans.add(buffer);
        }
        return ans;
    }
}
