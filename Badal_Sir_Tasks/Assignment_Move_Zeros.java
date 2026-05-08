class Assignment_Move_Zeros {
    public void moveZeroes(int[] numbersArray) {
        int nonZeroIndex = 0; // Pointer to place the next non-zero element
        
        // First pass: shift all non-zero elements to the front
        for(int i = 0; i < numbersArray.length; i++){
            if(numbersArray[i] != 0){
                numbersArray[nonZeroIndex++] = numbersArray[i];
            }
        }
        // Second pass: fill the remaining positions with zeros
        while(nonZeroIndex < numbersArray.length){
            numbersArray[nonZeroIndex++] = 0;
        }
    }
}