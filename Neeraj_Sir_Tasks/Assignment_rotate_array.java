import java.util.*;
class Assignment_rotate_array {
    public void rotate(int[] valList, int shiftBy) {
        int len = valList.length;
        // Rotates array by reversing segments.
        int effShift = shiftBy % len;
        if(effShift == 0){
            return;
        }
        reverseElements(0, len, valList);
        reverseElements(0, effShift, valList);
        reverseElements(effShift, len, valList);
    }
    
    static void reverseElements(int startPtr, int endPtr, int[] valList){
        // Swaps elements inwards.
        while(startPtr < endPtr){
            int tempVal = valList[startPtr];
            valList[startPtr] = valList[endPtr - 1];
            valList[endPtr - 1] = tempVal;
            startPtr++;
            endPtr--;
        }
    }
}