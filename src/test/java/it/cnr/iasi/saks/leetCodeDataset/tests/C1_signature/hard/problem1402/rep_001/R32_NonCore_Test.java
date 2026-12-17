package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R32_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {3, 4, 5};
        assertEquals(26, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-1, -2, -3};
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
    void testMixedWithSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-4, -3, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludingZero() {
        Solution subject = new Solution();
        int[] input = {-1, 0, 2};
        assertEquals(4, subject.maxSatisfaction(input));
    }

    @Test
    void testOneNegativeOnePositive() {
        Solution subject = new Solution();
        int[] input = {-5, 2};
        assertEquals(2, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeAllWithNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 2, 4};
        assertEquals(11, subject.maxSatisfaction(input));
    }

    @Test
    void testZeroAndPositive() {
        Solution subject = new Solution();
        int[] input = {0, 5};
        assertEquals(10, subject.maxSatisfaction(input));
    }

    @Test
    void testMultipleNegativesAndPositives() {
        Solution subject = new Solution();
        int[] input = {-3, -1, 2, 4};
        assertEquals(17, subject.maxSatisfaction(input));
    }
}
