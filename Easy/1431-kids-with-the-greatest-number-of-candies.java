/**
 * LeetCode #1431: Kids With the Greatest Number of Candies
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-19T08:51:33.091Z
 */

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        ArrayList<Boolean> result = new ArrayList<>();
        for(int i=0; i<candies.length; i++){
            if(candies[i]>max){
                max = candies[i];
            }
        }
        for(int i=0; i<candies.length; i++){
            if((candies[i]+extraCandies) >= max){
                result.add(i,true);
            }
            else{
                result.add(i,false);
            }
        }
    return result;
    }
}