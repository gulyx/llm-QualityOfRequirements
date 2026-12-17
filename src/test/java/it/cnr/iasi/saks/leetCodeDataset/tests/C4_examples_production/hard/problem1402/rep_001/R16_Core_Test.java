package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;

public class R16_Core_Test {

    @Test
    void testAllPositives() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        int expected = 20;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegatives() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithSomeIncluded() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        int expected = 14;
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
    void testTwoElementsWithNegativeAndPositive() {
        Solution subject = new Solution();
        int[] input = {-3, 5};
        int expected = 7;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testThreeElementsWithNegativeStart() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testThreeElementsAllIncluded() {
        Solution subject = new Solution();
        int[] input = {-3, 5, 6};
        int expected = 25;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testThreeElementsWithOneNegative() {
        Solution subject = new Solution();
        int[] input = {-4, 1, 5};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTwoElementsWithNegativeFirst() {
        Solution subject = new Solution();
        int[] input = {-1, 2};
        int expected = 3;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
