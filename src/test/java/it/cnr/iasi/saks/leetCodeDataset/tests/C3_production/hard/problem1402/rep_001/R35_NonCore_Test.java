package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R35_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {3, 2, 1};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(14, result);
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, -1};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    void testMixWithNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    void testIncludeSome() {
        Solution subject = new Solution();
        int[] satisfaction = {3, -1, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(12, result);
    }

    @Test
    void testSumZero() {
        Solution subject = new Solution();
        int[] satisfaction = {2, -2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(2, result);
    }

    @Test
    void testBreakOnNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {4, 3, -1, -3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(20, result);
    }

    @Test
    void testSumZeroAfterAdd() {
        Solution subject = new Solution();
        int[] satisfaction = {1, -1};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(1, result);
    }

    @Test
    void testAddNegativeButStillPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5, -1};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(9, result);
    }
}
