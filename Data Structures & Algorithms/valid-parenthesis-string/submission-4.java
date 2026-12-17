class Solution {
    public boolean checkValidString(String s) {
        char [] charArray = s.toCharArray();
        Stack<Integer> stack = new Stack<>();
        Stack<Integer> starStack = new Stack<>();
        for(int i=0;i<charArray.length;i++) {
            int c = charArray[i];
            if(c=='(') {
                stack.push(i);
            } else if(c=='*') {
                starStack.push(i);
            } else {
                if(!stack.isEmpty()) {
                    stack.pop();
                } else if(!starStack.isEmpty()) {
                    starStack.pop();
                } else {
                    return false;
                }
            }
        }
            
        while(!stack.isEmpty() && !starStack.isEmpty()) {
            if(stack.peek()<starStack.peek()) {
                stack.pop();
                starStack.pop();
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }
    
}
