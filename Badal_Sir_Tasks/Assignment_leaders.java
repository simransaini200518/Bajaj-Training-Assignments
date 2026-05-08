import java.util.*;
class Assignment_leaders {
    static ArrayList<Integer> leaders(int inputArray[]) {
        ArrayList<Integer> leadersList = new ArrayList<>();
        int arrayLength = inputArray.length;
        int currentMaxFromRight = -1; // Keep track of the maximum element found so far from the right
        
        // Traverse the array from right to left
        for(int i = arrayLength - 1; i >= 0; i--){
            // An element is a leader if it is greater than or equal to the max element to its right
            if(inputArray[i] >= currentMaxFromRight){
                leadersList.add(inputArray[i]);
                currentMaxFromRight = inputArray[i];
            }
        }
        // Reverse to maintain the original order of leaders
        Collections.reverse(leadersList);
        return leadersList;
    }
}
