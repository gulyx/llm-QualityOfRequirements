package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R38_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {3, 4, 5};
        int expected = 26;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testWithBeneficialNegatives() {
        Solution subject = new Solution();
        int[] input = {-3, 1, 4, 5};
        int expected = 31;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testNegativeNotBeneficial() {
        Solution subject = new Solution();
        int[] input = {-5, 2};
        int expected = 2;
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
        int[] input = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testZerosAndPositive() {
        Solution subject = new Solution();
        int[] input = {0, 0, 5};
        int expected = 15;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testNegativeAndPositivePair() {
        Solution subject = new Solution();
        int[] input = {-1, 3};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testComplexMix() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1, 2, 4};
        int expected = 17;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
