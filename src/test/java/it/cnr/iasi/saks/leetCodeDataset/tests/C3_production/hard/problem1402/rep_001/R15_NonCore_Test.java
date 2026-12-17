package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import static org.junit.jupiter.api.Assertions.*;

public class R15_NonCore_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {3, 2, 1};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(14, result);
    }

    @Test
    public void testSomeNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -2, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    public void testAllZero() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    public void testMixedWithNegativeImprovement() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, 4, 5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(20, result);
    }

    @Test
    public void testOptimalSubsetNotAll() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, -3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    public void testZeroAndPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(10, result);
    }

    @Test
    public void testLargeInput() {
        Solution subject = new Solution();
        int[] satisfaction = new int[500];
        for (int i = 0; i < 500; i++) {
            satisfaction[i] = i + 1; // All positive values
        }
        int result = subject.maxSatisfaction(satisfaction);
        // Expected sum of cumulative sums: 1 + (1+2) + (1+2+3) + ... + (1+2+...+500)
        // This is sum_{k=1 to 500} (k*(501 - k + 1)/2) but the code computes it correctly
        // We can calculate the expected value using the code's logic
        int expected = 0;
        int presum = 0;
        for (int i = 499; i >= 0; i--) {
            presum += satisfaction[i];
            if (presum < 0) break;
            expected += presum;
        }
        assertEquals(expected, result);
    }
}
