

// User function Template for Java
import java.util.*;
class Assignment_second_largest{
    public int getSecondLargest(int[] valList) {
        int len = valList.length;
        int maxVal = -1;
        int secMaxVal = -1;
        // Finds second largest element.
        int ptr = 0;
        while(ptr < len) {
            if(valList[ptr] > maxVal){
                secMaxVal = maxVal;
                maxVal = valList[ptr];
            }
            else if(valList[ptr] > secMaxVal && valList[ptr] < maxVal){
                secMaxVal = valList[ptr];
            }
            ptr++;
        }
        return secMaxVal;
    }
}