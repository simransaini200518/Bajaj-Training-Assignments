import java.util.*;
class Assignment_equillibrium {
    public static int findEquilibrium(int inputArray[]) {
        // Calculate the total sum of all elements in the array
        int totalSum = 0;
        for(int element : inputArray){
            totalSum += element;
        }
        
        int currentLeftSum = 0;
        for(int i = 0; i < inputArray.length; i++){
            // The sum of elements to the right is total sum minus left sum and the current element
            int rightSum = totalSum - currentLeftSum - inputArray[i];
            if(currentLeftSum == rightSum){
                return i; // Found the equilibrium index
            }
            currentLeftSum += inputArray[i]; // Add current element to left sum for the next iteration
        }
        return -1; // Equilibrium index not found
    }
}
