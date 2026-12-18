/**
 * LeetCode #2114: Maximum Number of Words Found in Sentences
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-18T15:26:44.607Z
 */

// Approach 1(counting words using split(" "))

// class Solution {
//     public int mostWordsFound(String[] sentences) {
//         int maxWords = 0;
//         for(int i=0; i < sentences.length ; i++){
//             String[] words = sentences[i].split(" ");
//             if(words.length > maxWords){
//                 maxWords = words.length;
//             }
//         }
//         return maxWords;
//     }
// }

//Approach 2(counting spaces)

class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxWords = 0;
        int wordCount = 0;
        for(int i=0; i < sentences.length ; i++){
            int spaceCount = 0;
            for(int j=0; j< sentences[i].length(); j++){
                if(sentences[i].charAt(j) == ' '){
                    spaceCount += 1;
                    wordCount = spaceCount+1;
                }
            } 
            if(wordCount > maxWords){
                maxWords = wordCount;
            }
        }
        return maxWords;
    }
}