/**
 * LeetCode #2114: Maximum Number of Words Found in Sentences
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-18T15:02:18.208Z
 */

class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxWords = 0;
        for(int i=0; i < sentences.length ; i++){
            String[] words = sentences[i].split(" ");
            if(words.length > maxWords){
                maxWords = words.length;
            }
        }
        return maxWords;
    }
}