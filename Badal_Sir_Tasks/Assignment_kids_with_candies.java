import java.util.*;
class Assignment_kids_with_candies {
    public List<Boolean> kidsWithCandies(int[] candyCounts, int extraCandies) {
        List<Boolean> resultList = new ArrayList<>();
        int maxCandies = candyCounts[0];
        int totalKids = candyCounts.length;
        
        // Find the maximum number of candies any kid currently has
        for(int i = 0; i < totalKids; i++){
            if(candyCounts[i] > maxCandies){
                maxCandies = candyCounts[i];
            }
        }
        
        // Check if adding extra candies makes them have the most candies
        for(int i = 0; i < totalKids; i++){
            if(candyCounts[i] + extraCandies >= maxCandies){
                resultList.add(true);
            }
            else{
                resultList.add(false);
            }
        }
        return resultList;
    }
}