package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;

public class R2_NonCore_Test {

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
    void testMixWithBestLastTwo() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, 4};
        assertEquals(6, subject.maxSatisfaction(satisfaction));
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
    void testIncludesZero() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 0, 3};
        assertEquals(6, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testBestWithSomeNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {1, -3, 4};
        assertEquals(9, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testLargerArrayWithMix() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 1, 2, 3};
        assertEquals(19, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testBestMiddleSubset() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, 1, 2};
        assertEquals(6, subject.maxSatisfaction(satisfaction));
    }
}
