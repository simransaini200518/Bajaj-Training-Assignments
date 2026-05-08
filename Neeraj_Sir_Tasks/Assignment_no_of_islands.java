import java.util.*;
class Assignment_no_of_islands {
    public int numIslands(char[][] gridMatrix) {
        int islandCnt = 0;
        // Counts number of islands using DFS.
        int rPtr = 0;
        while(rPtr < gridMatrix.length){
            int cPtr = 0;
            while(cPtr < gridMatrix[0].length){
                if(gridMatrix[rPtr][cPtr] == '1'){
                    islandCnt++;
                    depthFirstSearch(rPtr, cPtr, gridMatrix);
                }
                cPtr++;
            }
            rPtr++;
        }
        return islandCnt;
    }
    
    static void depthFirstSearch(int rPtr, int cPtr, char[][] gridMatrix){
        // Explores island boundaries and marks visited cells.
        if(rPtr < 0 || rPtr >= gridMatrix.length || cPtr < 0 || cPtr >= gridMatrix[0].length || gridMatrix[rPtr][cPtr] == '0'){
            return;
        }
        gridMatrix[rPtr][cPtr] = '0';
        depthFirstSearch(rPtr + 1, cPtr, gridMatrix);
        depthFirstSearch(rPtr, cPtr + 1, gridMatrix);
        depthFirstSearch(rPtr, cPtr - 1, gridMatrix);
        depthFirstSearch(rPtr - 1, cPtr, gridMatrix);
    }
}