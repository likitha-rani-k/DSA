/**
 * LeetCode #1047: Remove All Adjacent Duplicates In String
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-26T14:31:40.192Z
 */

class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if (!stack.isEmpty() && ch == stack.peek()){
                stack.pop();
            }
            else{
                stack.push(ch);
            }
        }
        while(!stack.isEmpty()){
            sb.append(stack.pop()); //pops the top frst we need from bottom so either use removelast() here or reverse stringbuilder as shown below
        }
        return sb.reverse().toString();
    }
}