package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R38_NonCore_Test {

    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testExample2() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        int expected = 20;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testExample3() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        int expected = 0;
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
        int[] input = {-3};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllPositives() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3, 4};
        int expected = 30;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-2, -1, 3};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeHelpful() {
        Solution subject = new Solution();
        int[] input = {-3, 5, 6};
        int expected = 25;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testStopMidway() {
        Solution subject = new Solution();
        int[] input = {-5, 3, 5};
        int expected = 16;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAnotherIncludeNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 2, 4};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
