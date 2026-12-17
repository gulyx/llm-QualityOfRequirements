package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R16_NonCore_Test {

    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {3, 1, 2};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -1, -3};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testMixedWithPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-3, 1, 2};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeHighestOnly() {
        Solution subject = new Solution();
        int[] input = {-5, 10, -2};
        int expected = 21;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testWithZeros() {
        Solution subject = new Solution();
        int[] input = {-1, 0, 0, 5};
        int expected = 19;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testPartialSelection() {
        Solution subject = new Solution();
        int[] input = {5, -2, -3};
        int expected = 8;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludingZeroAndPositive() {
        Solution subject = new Solution();
        int[] input = {-2, 0, 3};
        int expected = 7;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
