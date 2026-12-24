class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> exprStack = new ArrayDeque<>();
        for (String s : tokens) {
            if (!s.equals("+") && !s.equals("-") && !s.equals("*") && !s.equals("/")) {
                // is a number then we go here
                //push to stack
                int val2 = Integer.parseInt(s);
                exprStack.push(val2);
            } else {
                // is an OP then we go here
                //pop two items and evaluate.
                int val = exprStack.peekFirst();
                exprStack.pop();
                int val2 = exprStack.peekFirst();
                exprStack.pop();
                int ans = switch(s){
                    case "+" -> val2 + val;
                    case "-" -> val2 - val;
                    case "*" -> val2 * val;
                    default -> val2 / val;
                };
                exprStack.push(ans);
            }
        }
        return exprStack.peek();
    }
}
