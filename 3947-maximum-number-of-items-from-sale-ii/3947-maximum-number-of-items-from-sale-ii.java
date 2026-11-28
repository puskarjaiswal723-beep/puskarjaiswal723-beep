
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        int[] gain = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }
        for (int f = 1; f <= n; f++) {
            for (int j = f; j <= n; j += f) {
                gain[f] += freq[j];
            }

            if (freq[f] > 0) {
                gain[f]--;
            }
        }
        Arrays.sort(items, (a, b) -> 
            Integer.compare(a[1], b[1])
        );

        int ans = 0;

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            if (price >= 2L * minPrice) {
                break;
            }

            if (gain[factor] == 0) {
                continue;
            }

            int take = Math.min(gain[factor], budget / price);

            ans += 2 * take;
            budget -= take * price;
        }
        ans += budget / minPrice;
        return ans;
    }
}
