/**
 * LeetCode #921: Minimum Add to Make Parentheses Valid
 * Difficulty: Medium
 * Language: Java
 * Date: 2026-12-27T06:38:52.644Z
 */

class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0;
        int add = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '('){
                open += 1;
            }
            else if(s.charAt(i) == ')' && open>0){
                open--;
            }
            else{
                add++;
            }
        }
        return open+add; //open = no.of unmatched '(' , add = no.of unmatched ')' . 
    }
}