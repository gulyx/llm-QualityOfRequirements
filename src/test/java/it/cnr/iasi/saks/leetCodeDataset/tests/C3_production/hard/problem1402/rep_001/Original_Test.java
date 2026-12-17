package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Original_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -4, -3};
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
    void testBeneficialNegatives() {
        Solution subject = new Solution();
        int[] input = {-2, 1, 2, 3};
        int expected = 18;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSomeNegativesButNotAllIncluded() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2, 3};
        int expected = 15;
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
    void testSingleZero() {
        Solution subject = new Solution();
        int[] input = {0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTwoElementsWithNegativeAndPositive() {
        Solution subject = new Solution();
        int[] input = {-1, 2};
        int expected = 3;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTwoNegatives() {
        Solution subject = new Solution();
        int[] input = {-2, -3};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
