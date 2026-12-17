package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import static org.junit.jupiter.api.Assertions.*;

class R2_Core_Test {
    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithNegatives() {
        Solution subject = new Solution();
        int[] input = {-2, -1, 5};
        int expected = 11;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-3};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAddingNegativeIsBeneficial() {
        Solution subject = new Solution();
        int[] input = {-1, 3, 2};
        int expected = 12;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testOptimalSubsetNotEntireArray() {
        Solution subject = new Solution();
        int[] input = {3, -2, 2};
        int expected = 11;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithBreak() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMultipleNegativesWithPositive() {
        Solution subject = new Solution();
        int[] input = {-3, -2, -1, 4};
        int expected = 8;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAnotherMixedCase() {
        Solution subject = new Solution();
        int[] input = {-4, -3, 5};
        int expected = 7;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
