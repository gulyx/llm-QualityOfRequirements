package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R24_Core_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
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
    void testIncludeNegativeForHigherSum() {
        Solution subject = new Solution();
        int[] input = {-4, 10};
        assertEquals(16, subject.maxSatisfaction(input));
    }

    @Test
    void testWithZeros() {
        Solution subject = new Solution();
        int[] input = {0, 2, 3};
        assertEquals(13, subject.maxSatisfaction(input));
    }

    @Test
    void testMultipleNegativesAndPositives() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 1, 4};
        assertEquals(11, subject.maxSatisfaction(input));
    }

    @Test
    void testBestSuffixWithThreeElements() {
        Solution subject = new Solution();
        int[] input = {-5, -4, 3, 5};
        assertEquals(17, subject.maxSatisfaction(input));
    }

    @Test
    void testNegativeWithMultiplePositives() {
        Solution subject = new Solution();
        int[] input = {-1, 3, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testLongerSuffixOptimal() {
        Solution subject = new Solution();
        int[] input = {-3, -2, 1, 2, 3};
        assertEquals(19, subject.maxSatisfaction(input));
    }
}
