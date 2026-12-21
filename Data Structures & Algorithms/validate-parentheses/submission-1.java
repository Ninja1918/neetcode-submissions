class Solution {
    public boolean isValid(String s) {
        Deque<Character> stk = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (!stk.isEmpty() && (c == ')' && stk.peekFirst() == '(' || c == ']' && stk.peekFirst() == '['
                || c == '}' && stk.peekFirst() == '{')) {
                stk.pop();
            } else {
                stk.push(c);
            }
        }
        if(!stk.isEmpty()){
            return false;
        }
        return true;
    }
}
