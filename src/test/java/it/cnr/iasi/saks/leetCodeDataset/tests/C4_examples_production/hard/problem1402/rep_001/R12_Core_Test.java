package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R12_Core_Test {

    @Test
    void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testExample2() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        int expected = 20;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testExample3() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllPositiveWithSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-1, 3, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeLastTwo() {
        Solution subject = new Solution();
        int[] input = {-5, 0, 5};
        int expected = 10;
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
    void testIncludeNegativeButPositiveCumulative() {
        Solution subject = new Solution();
        int[] input = {5, -1, -2};
        int expected = 11;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositiveElement() {
        Solution subject = new Solution();
        int[] input = {10};
        int expected = 10;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegativeElement() {
        Solution subject = new Solution();
        int[] input = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeAllWithNegativeStart() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        int expected = 12;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
