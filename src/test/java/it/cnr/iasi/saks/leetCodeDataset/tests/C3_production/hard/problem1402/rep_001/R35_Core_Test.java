package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R35_Core_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMixedWithAllIncluded() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 3, 4};
        assertEquals(17, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMixedWithZero() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 0, 3};
        assertEquals(7, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testOptimalSubsetNotFullArray() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 1, 1};
        assertEquals(6, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testBreakEarlyDueToNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-4, 1, 2};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMultiplePositivesWithNegativeIncluded() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -1, 2, 5};
        assertEquals(21, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllIncludedWithPositiveSum() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(satisfaction));
    }
}
