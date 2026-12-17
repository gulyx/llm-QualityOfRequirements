package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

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
        int[] input = {-5, -3, -1};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeOneNegative() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(input));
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
    void testIncludeBeneficialNegative() {
        Solution subject = new Solution();
        int[] input = {-3, 5, 5};
        assertEquals(22, subject.maxSatisfaction(input));
    }

    @Test
    void testZerosAndPositives() {
        Solution subject = new Solution();
        int[] input = {0, 2, 3};
        assertEquals(13, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testMiddleSuffixOptimal() {
        Solution subject = new Solution();
        int[] input = {-4, -3, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeNegativeWithMultiplePositives() {
        Solution subject = new Solution();
        int[] input = {-5, -2, 1, 3};
        assertEquals(9, subject.maxSatisfaction(input));
    }
}
