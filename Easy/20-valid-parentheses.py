/**
 * LeetCode #20: Valid Parentheses
 * Difficulty: Easy
 * Language: Python3
 * Date: 2026-12-03T17:03:10.248Z
 */

class stack:
    def __init__(self,capacity):
        self.capacity = capacity
        self.stack = [None] * capacity
        self.top = -1

    def push(self,item):
        if self.top == self.capacity - 1:
            print ("Overflow")
        else:
            self.top += 1
            self.stack[self.top] = item

    def pop(self):
        if self.top == -1:
            print ("Underflow")
            return None
        else:
            item = self.stack[self.top]
            self.top -= 1
            return item

    def par_mat(self,expression):
        st = stack(len(expression))

        for ch in expression:
            if ch in "({[":
                st.push(ch)

            elif ch in ")}]":
                if st.top == -1 :
                    return False

                top = st.pop()

                if((ch == ')' and top != '(') or 
                  (ch == "}" and top != "{") or 
                  (ch == "]" and top != "[")):
                  return False
        return st.top == -1

class Solution:
    def isValid(self, s: str) -> bool:
        obj = stack(len(s))
        return obj.par_mat(s)

        