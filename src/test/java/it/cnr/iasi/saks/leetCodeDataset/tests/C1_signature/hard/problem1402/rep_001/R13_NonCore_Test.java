package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class R13_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        int expected = 14; // 1*1 + 2*2 + 3*3
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        int expected = 0; // Take nothing
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testZeroOnly() {
        Solution subject = new Solution();
        int[] satisfaction = {0};
        int expected = 0; // Take the zero
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testIncludeOneNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 3, 4};
        int expected = 13; // -5*1 + 3*2 + 4*3
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testOnePositiveAfterNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, 1};
        int expected = 1; // Take only the 1
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSubsetOfSorted() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -1, 2, 3};
        int expected = 12; // -1*1 + 2*2 + 3*3
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testZerosWithNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 0, 0};
        int expected = 0; // Take last two zeros
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMultipleNegativesOnePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -1, 5};
        int expected = 12; // -1*1 -1*2 + 5*3
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int expected = 5; // Take the single positive
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        int expected = 0; // Take nothing
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }
}
