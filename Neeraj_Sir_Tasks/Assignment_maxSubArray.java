import java.util.*;
class Assignment_maxSubArray {
    public int maxSubArray(int[] valList) {
        int currSum = 0;
        int maxSum = valList[0];
        // Finds max contiguous subarray sum.
        int ptr = 0;
        while(ptr < valList.length){
            int currVal = valList[ptr];
            currSum = Math.max(currVal, currSum + currVal);
            maxSum = Math.max(maxSum, currSum);
            ptr++;
        }
        return maxSum;
    }
}