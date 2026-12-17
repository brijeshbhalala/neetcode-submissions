class Solution {
    public int evalRPN(String[] tokens) {
        int result = 0;
        Stack<Integer> stack = new Stack<Integer>();
        for(int i=0;i<tokens.length;i++) {
            if(tokens[i].equals("+")) {
                int firstNum = Integer.valueOf(stack.pop());
                int secondNum = stack.pop();
                result = firstNum + secondNum;
                stack.push(result);
            } else if(tokens[i].equals("-")) {
                int firstNum = Integer.valueOf(stack.pop());
                int secondNum = stack.pop();
                result = secondNum - firstNum;
                stack.push(result); 
            } else if(tokens[i].equals("*")) {
                int firstNum = Integer.valueOf(stack.pop());
                int secondNum = stack.pop();
                result = secondNum*firstNum;
                stack.push(result);
            } else if(tokens[i].equals("/")) {
                int firstNum = Integer.valueOf(stack.pop());
                int secondNum = stack.pop();
                result = secondNum/firstNum;
                stack.push(result);
            } else {
                stack.push(Integer.valueOf(tokens[i]));
            }  
        }
        return stack.pop();
    }

    private boolean isSpecialToken(String token) {
        if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
            return true;
        }
        return false;
    }
}
