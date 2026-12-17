package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R7And33_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {5, 4, 3};
        assertEquals(26, subject.maxSatisfaction(input));
    }

    @Test
    void testSomeNegativesWithPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-1, -1, 3, 4};
        assertEquals(22, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegatives() {
        Solution subject = new Solution();
        int[] input = {-3, -2, -1};
        assertEquals(0, subject.maxSatisfaction(input));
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
    void testMixedWithBreakAfterSome() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testZeroSumCase() {
        Solution subject = new Solution();
        int[] input = {-2, 2};
        assertEquals(2, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testBreakAtZero() {
        Solution subject = new Solution();
        int[] input = {-3, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testFullInclusionWithNegatives() {
        Solution subject = new Solution();
        int[] input = {-2, -1, 3, 4};
        assertEquals(21, subject.maxSatisfaction(input));
    }
}
