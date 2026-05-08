import java.util.*;
class Assignment_best_time_buy_sell_stocks {
    public int maxProfit(int[] priceList) {
        int minPrice = Integer.MAX_VALUE;
        int maxProf = 0;
        // Calculates maximum possible profit.
        int ptr = 0;
        while(ptr < priceList.length){
            int currPrice = priceList[ptr];
            if(currPrice < minPrice){
                minPrice = Math.min(minPrice, currPrice);
            }
            else{
                int currProf = currPrice - minPrice;
                maxProf = Math.max(maxProf, currProf);
            }
            ptr++;
        }
        return maxProf;
    }
}