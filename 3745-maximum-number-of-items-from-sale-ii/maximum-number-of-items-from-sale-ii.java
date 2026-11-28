class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
       int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;
        
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }
        
        int[] factorCount = new int[maxFactor + 1];
        for (int[] item : items) {
            factorCount[item[0]]++;
        }
        
        int[] multiplesCount = new int[maxFactor + 1];
        TreeMap<Integer, Long> dealsByPrice = new TreeMap<>();
        
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            
            if (price >= minPrice * 2) {
                continue;
            }
            
            if (multiplesCount[factor] == 0) {
                for (int mult = factor; mult <= maxFactor; mult += factor) {
                    multiplesCount[factor] += factorCount[mult];
                }
            }
            
            long freeCopies = multiplesCount[factor] - 1;
            if (freeCopies > 0) {
                dealsByPrice.merge(price, freeCopies, Long::sum);
            }
        }
        
        long remBudget = budget;
        long totalItems = 0;
        
        for (Map.Entry<Integer, Long> entry : dealsByPrice.entrySet()) {
            long price = entry.getKey();
            long availableDeals = entry.getValue();
            
            if (remBudget < price) {
                break;
            }
            
            long buyCount = Math.min(availableDeals, remBudget / price);
            remBudget -= buyCount * price;
            totalItems += buyCount * 2;
        }
        
        totalItems += remBudget / minPrice;
        return (int) totalItems; 
    }
}