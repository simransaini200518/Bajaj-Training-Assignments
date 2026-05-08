import java.util.*;
class Assignment_union_of_unordered_array {
    public static ArrayList<Integer> findUnion(int[] arrA, int[] arrB) {
        // Computes union of unordered arrays.
        TreeSet<Integer> valSet = new TreeSet<>();
        ArrayList<Integer> resList = new ArrayList<>();
        
        int ptrA = 0;
        while(ptrA < arrA.length){
            valSet.add(arrA[ptrA]);
            ptrA++;
        }
        int ptrB = 0;
        while(ptrB < arrB.length){
            valSet.add(arrB[ptrB]);
            ptrB++;
        }
        Iterator<Integer> setIter = valSet.iterator();
        while(setIter.hasNext()){
            resList.add(setIter.next());
        }
        return resList;
    }
}