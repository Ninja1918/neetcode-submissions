class Solution {

    public String encode(List<String> strs) {
        String ans = new String("");
        //iterate over the strings.
        for(String str : strs){
        //push chars to one list.
            ans += Integer.toString(str.length()) + "#" + str;
        }
        return ans;
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        if(str.length() == 0){
            return new ArrayList<>();
        }
        int itr = 0;
        Boolean isActualStr = false;
        String buffer = new String("");
        for(char c : str.toCharArray()){
            if(!isActualStr){
                //we are on the left side of the encoding
                if(c == '#'){
                    itr = Integer.parseInt(buffer);
                    buffer = new String("");
                    isActualStr = !isActualStr;
                } else {
                    buffer += c;
                }
            } else{
                if(itr > 0){
                    buffer += c;
                }else{
                    ans.add(buffer);
                    buffer = new String("");
                    isActualStr = !isActualStr;
                    
                    buffer += c;
                }
                --itr;
            }
        }
        if(isActualStr){
            ans.add(buffer);
        }
        return ans;
    }
}
