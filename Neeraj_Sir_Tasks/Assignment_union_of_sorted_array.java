import java.util.*;
class Assignment_union_of_sorted_array {
    public static ArrayList<Integer> findUnion(int arrA[], int arrB[]) {
        // Computes union of two sorted arrays.
        ArrayList<Integer> resList = new ArrayList<>();
        int ptrA = 0;
        int ptrB = 0;

        while (ptrA < arrA.length && ptrB < arrB.length) {
            if (arrA[ptrA] <= arrB[ptrB]) {
                if (resList.size() == 0 || resList.get(resList.size() - 1) != arrA[ptrA]) {
                    resList.add(arrA[ptrA]);
                }
                ptrA++;
            }
            else {
                if (resList.size() == 0 || resList.get(resList.size() - 1) != arrB[ptrB]) {
                    resList.add(arrB[ptrB]);
                }
                ptrB++;
            }
        }

        while (ptrA < arrA.length) {
            if (resList.size() == 0 || resList.get(resList.size() - 1) != arrA[ptrA]) {
                resList.add(arrA[ptrA]);
            }
            ptrA++;
        }

        while (ptrB < arrB.length) {
            if (resList.size() == 0 || resList.get(resList.size() - 1) != arrB[ptrB]) {
                resList.add(arrB[ptrB]);
            }
            ptrB++;
        }

        return resList;
    }
}