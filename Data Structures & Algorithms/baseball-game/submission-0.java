class Solution {
    public int calPoints(String[] operations) {
        int score = 0;
        Stack<Integer> stack = new Stack<Integer>();
        for(int i=0; i<operations.length; i++) {
            if(operations[i].equals("+")) {
                int sum = stack.peek() + stack.get(stack.size()-2);
                System.out.println(sum);
                stack.push(sum);
            } else if(operations[i].equals("C")) {
                stack.pop();
            } else if(operations[i].equals("D")) {
                stack.push(stack.peek() * 2);
            } else {
                stack.push(Integer.valueOf(operations[i]));
            }
        }
        System.out.println(stack);
        while(!stack.isEmpty()){
            score+=stack.pop();
        }
        return score;
    }
}