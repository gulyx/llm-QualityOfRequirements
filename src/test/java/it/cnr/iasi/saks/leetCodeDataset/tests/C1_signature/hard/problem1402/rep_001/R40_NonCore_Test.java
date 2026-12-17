package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

public class R40_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {5, 3, 4};
        int expected = 5 * 1000 + 4 * 2000 + 3 * 3000; // 22000
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-1, -2, -3};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositiveAndNegative() {
        Solution subject = new Solution();
        int[] input = {3, -1};
        assertEquals(3000, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5000, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testZeroSatisfaction() {
        Solution subject = new Solution();
        int[] input = {0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeSubsetOfPositiveAndNegative() {
        Solution subject = new Solution();
        int[] input = {4, 3, -1};
        int expected = 4 * 1000 + 3 * 2000; // 10000
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeSubsetWithNegativeContribution() {
        Solution subject = new Solution();
        int[] input = {5, 4, -10};
        int expected = 5 * 1000 + 4 * 2000; // 13000
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMaxNWithAllOnes() {
        Solution subject = new Solution();
        int n = 500;
        int[] input = new int[n];
        Arrays.fill(input, 1);
        int expected = (n * (n + 1) / 2) * 1000; // 125250000
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeSubsetWithHigherValues() {
        Solution subject = new Solution();
        int[] input = {10, 8, -5};
        int expected = 10 * 1000 + 8 * 2000; // 26000
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
