package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R16_Core_Test {

    @Test
    public void testAllPositiveNumbers() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegativeNumbers() {
        Solution subject = new Solution();
        int[] input = {-5, -4, -3};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositiveElement() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegativeElement() {
        Solution subject = new Solution();
        int[] input = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testMixedWithNegativeButPositivePrefixSum() {
        Solution subject = new Solution();
        int[] input = {-3, 5, 6};
        int expected = 25;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAddingNegativeMakesPrefixSumNegative() {
        Solution subject = new Solution();
        int[] input = {-5, 3, 4};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeLastTwoElementsOnly() {
        Solution subject = new Solution();
        int[] input = {-4, -3, 1};
        int expected = 1;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testWithZerosIncluded() {
        Solution subject = new Solution();
        int[] input = {-1, 0, 0, 5};
        int expected = 19;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testMultipleOnes() {
        Solution subject = new Solution();
        int[] input = {1, 1, 1};
        int expected = 6;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
