class Assignment_single_number {
    public int singleNumber(int[] valList) {
        // Finds unique number via XOR.
        int resVal = 0;
        int ptr = 0;
        while(ptr < valList.length){
            resVal ^= valList[ptr];
            ptr++;
        }
        return resVal;
    }
}