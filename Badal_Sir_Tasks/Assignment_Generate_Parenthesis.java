import java.util.*;
class Assignment_Generate_Parenthesis {
    public List<String> generateParenthesis(int numPairs) {
        ArrayList<String> resultList = new ArrayList<>();
        generateCombinations(resultList, numPairs, 0, 0, "");
        return resultList;
    }
    
    static void generateCombinations(ArrayList<String> resultList, int numPairs, int openCount, int closeCount, String currentString){
        // Base case: if the current string has reached the maximum length, add it to results
        if(currentString.length() == 2 * numPairs){
            resultList.add(new String(currentString));
            return;
        }
        // Add an open parenthesis if we haven't reached the limit
        if(openCount < numPairs){
            generateCombinations(resultList, numPairs, openCount + 1, closeCount, currentString + "(");
        }
        // Add a close parenthesis if there are unmatched open parentheses
        if(closeCount < openCount){
            generateCombinations(resultList, numPairs, openCount, closeCount + 1, currentString + ")");
        }
    }
}