import java.util.*;
class Assignment_contains_duplicate {
    public boolean containsDuplicate(int[] numbersArray) {
        // A HashSet prevents storing duplicate elements
        HashSet<Integer> seenNumbers = new HashSet<>();
        for(int currentNum : numbersArray){
            // Set.add() returns false if the element already exists
            if(!seenNumbers.add(currentNum)){
                return true;
            }
        }
        return false; // No duplicates exist
    }
}