package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R40_NonCore_Test {

    @Test
    void testAllPositiveNumbers() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegativeNumbers() {
        Solution subject = new Solution();
        int[] input = {-1, -2, -3};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeNegativeImprovesSum() {
        Solution subject = new Solution();
        int[] input = {-4, 1, 2, 3};
        int expected = 16;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositiveNumber() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegativeNumber() {
        Solution subject = new Solution();
        int[] input = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testZeroInArray() {
        Solution subject = new Solution();
        int[] input = {-1, 0, 2};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testBreakOnNegativePresum() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 1, 2};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testDuplicates() {
        Solution subject = new Solution();
        int[] input = {2, 2, 2};
        int expected = 12;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testOptimalSubsetNotAll() {
        Solution subject = new Solution();
        int[] input = {-3, 1, 2};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMaxSizeAllPositive() {
        Solution subject = new Solution();
        int[] input = new int[500];
        for (int i = 0; i < 500; i++) {
            input[i] = i + 1;
        }
        // Calculate expected value
        int expected = 0;
        int presum = 0;
        for (int i = 499; i >= 0; i--) {
            presum += input[i];
            expected += presum;
        }
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
