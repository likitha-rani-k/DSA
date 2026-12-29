/**
 * LeetCode #150: Evaluate Reverse Polish Notation
 * Difficulty: Medium
 * Language: Java
 * Date: 2026-12-29T14:33:47.306Z
 */

class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=0; i<tokens.length; i++){
            String token = tokens[i];

            if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")){
                int b = stack.pop();
                int a = stack.pop(); //no need to use parseInt bcz stack is already defined as integer. while pushing numbers you used parseint so integer only will be stored no need to parse again just pop. 
                
                if(token.equals("+")){
                    stack.push(a+b); //no need parse bcz it is the integer result of operation on two integers.
                }
                else if(token.equals("-")){
                    stack.push(a-b);
                }
                else if(token.equals("*")){
                    stack.push(a*b);
                }
                else if(token.equals("/")){
                    stack.push(a/b);
                }
            }
            else{
                stack.push(Integer.parseInt(token));
                //while pushing we use this bcz we cant push a string vaue directly into an integer stack so convert and push the number 
            }
            
        }
        return stack.pop();
    }
}