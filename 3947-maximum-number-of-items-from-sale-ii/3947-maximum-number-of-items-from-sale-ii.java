import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;
       
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }        
        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }
        
        int[] gain = new int[maxFactor + 1];

        for (int f = 1; f <= maxFactor; f++) {

            int count = 0;
            
            for (int j = f; j <= maxFactor; j += f) {
                count += freq[j];
            }            
            gain[f] = count - 1;
        }

        
        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        long remaining = budget, answer = 0;
        
        for (int[] item : items) {

            int factor = item[0];
            long price = item[1];
           
            if (price > 2L * minPrice) {
                break;
            }

            long available = gain[factor];
            
            long take = Math.min(
                available,
                remaining / price
            );
            
            answer += 2L * take;

            remaining -= take * price;
            
            if (take < available) {
                break;
            }
        }
        
        answer += remaining / minPrice;

        return (int) answer;
    }
}