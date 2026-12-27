/**
 * LeetCode #1249: Minimum Remove to Make Valid Parentheses
 * Difficulty: Medium
 * Language: Java
 * Date: 2026-12-27T08:46:02.162Z
 */

class Solution {
    public String minRemoveToMakeValid(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        Set<Integer> invalid = new HashSet<>();
        StringBuilder res = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if (Character.isLetter(s.charAt(i))){
                continue;
            }
            else if(s.charAt(i) == '('){
                open.push(i);
            }
            else if(s.charAt(i) == ')' && !open.isEmpty()){
                open.pop();
            }
            else{
                invalid.add(i);
            }
        }

        for(int i=0; i<s.length(); i++){
            if(!invalid.contains(i) && !open.contains(i)){
                res.append(s.charAt(i));
            }
        }
        return res.toString();
    }
}