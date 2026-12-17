package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R24_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -4, -3};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithProfitableNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 2, 4};
        assertEquals(13, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testZerosAndPositive() {
        Solution subject = new Solution();
        int[] input = {0, 0, 5};
        assertEquals(15, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testZeroAndPositive() {
        Solution subject = new Solution();
        int[] input = {0, 3};
        assertEquals(6, subject.maxSatisfaction(input));
    }

    @Test
    void testPrefixSumZero() {
        Solution subject = new Solution();
        int[] input = {-2, 2};
        assertEquals(2, subject.maxSatisfaction(input));
    }

    @Test
    void testMaxSizeAllOnes() {
        Solution subject = new Solution();
        int[] input = new int[500];
        for (int i = 0; i < 500; i++) {
            input[i] = 1;
        }
        int expected = 500 * 501 / 2;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
