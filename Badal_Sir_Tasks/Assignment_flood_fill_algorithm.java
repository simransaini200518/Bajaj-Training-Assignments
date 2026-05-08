import java.util.*;
class Assignment_flood_fill_algorithm {
    static int totalRows = 0;
    static int totalCols = 0;
    
    public int[][] floodFill(int[][] imageGrid, int startRow, int startCol, int newColor) {
        totalRows = imageGrid.length;
        totalCols = imageGrid[0].length;
        int originalColor = imageGrid[startRow][startCol];
        
        // If the starting pixel is already the new color, no need to flood fill
        if(originalColor == newColor) return imageGrid;
        performFloodFill(imageGrid, startRow, startCol, newColor, originalColor);
        return imageGrid;
    }
    static void performFloodFill(int[][] imageGrid, int row, int col, int newColor, int originalColor){
        // Base cases: check array bounds and if the pixel matches the original color
        if(row < 0 || row >= totalRows || col < 0 || col >= totalCols || imageGrid[row][col] != originalColor){
            return;
        }
        // Change the color of the current pixel and recurse in all 4 directions
        imageGrid[row][col] = newColor;
        performFloodFill(imageGrid, row + 1, col, newColor, originalColor);
        performFloodFill(imageGrid, row - 1, col, newColor, originalColor);
        performFloodFill(imageGrid, row, col + 1, newColor, originalColor);
        performFloodFill(imageGrid, row, col - 1, newColor, originalColor);
    }

}