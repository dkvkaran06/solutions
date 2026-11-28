import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int cheapest = Integer.MAX_VALUE;
        int maxFactor = 0;

        // Step 1: Find the cheapest item price and the maximum factor value
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            cheapest = Math.min(cheapest, item[1]);
        }

        // Step 2: Count frequency of each factor and aggregate multiples (Sieve approach)
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        for (int i = 1; i <= maxFactor; i++) {
            if (freq[i] > 0) {
                for (int multiple = 2 * i; multiple <= maxFactor; multiple += i) {
                    freq[i] += freq[multiple];
                }
            }
        }

        // Step 3: Collect profitable 2-for-1 opportunities sorted by price
        TreeMap<Long, Long> costCount = new TreeMap<>();
        for (int[] item : items) {
            int cost = item[1];
            // Subtract 1 to exclude the item itself from its multiple count
            int freeOpportunities = freq[item[0]] - 1; 

            if (freeOpportunities > 0 && cost <= 2L * cheapest) {
                costCount.put(
                    (long) cost,
                    costCount.getOrDefault((long) cost, 0L) + freeOpportunities
                );
            }
        }

        // Step 4: Greedily buy the cheapest 2-for-1 pairs first
        long totalItems = 0;
        long remainingBudget = budget;

        for (Map.Entry<Long, Long> entry : costCount.entrySet()) {
            long cost = entry.getKey();
            long availablePairs = entry.getValue();

            long pairsToBuy = Math.min(availablePairs, remainingBudget / cost);
            totalItems += 2 * pairsToBuy;
            remainingBudget -= pairsToBuy * cost;
        }

        // Step 5: Spend any leftover budget on the cheapest single item
        totalItems += remainingBudget / cheapest;

        return (int) totalItems;
    }
}
