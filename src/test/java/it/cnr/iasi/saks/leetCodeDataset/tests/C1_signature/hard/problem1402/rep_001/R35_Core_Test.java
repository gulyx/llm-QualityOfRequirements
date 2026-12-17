package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R35_Core_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMixedWithNegativesAndPositives() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, 2, 4};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSubsetOptimal() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 0, 2};
        int expected = 4;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMiddleSubset() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 3, 5};
        int expected = 19;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testBigPositiveAfterNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-4, -3, -2, 100};
        int expected = 384;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMultipleNegativesBeforeBigSubset() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -1, 3, 4};
        int expected = 22;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }
}
