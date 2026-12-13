package dsa_practice.contests.leetcode.w532;

import java.util.HashMap;
import java.util.Map;

public class p2 {
    
}

class Solution {
    public long countPairs(int[] nums, int d) {
        long count = 0;
        Map<Integer, Integer> indicies = new HashMap<>();
        Map<Integer, Integer> counts = new HashMap<>();
        for(int j = 0; j < nums.length; j++) {
            int sum = 0, num = nums[j];
            while ( num > 0 ) {
                sum += num % 10;
                num /= 10;
            }
            int i = indicies.getOrDefault(sum, -1), 
                c = counts.getOrDefault(sum, 0);
            if ( i != -1 ) {
                c++;
                if ( j - i >= d ) count += c;
                counts.put(sum, c);
            }            
            indicies.put(sum, j);
        }
        return count;
    }
}