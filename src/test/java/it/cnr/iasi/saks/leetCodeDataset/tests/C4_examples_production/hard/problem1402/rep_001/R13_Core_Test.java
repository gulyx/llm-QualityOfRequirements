package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class R13_Core_Test {

    @Test
    void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        int expected = 14;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testExample2() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        int expected = 20;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testExample3() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        int expected = 0;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllPositiveNumbers() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3, 4};
        int expected = 30;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithOnePositive() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1, 2};
        int expected = 3;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeLastTwoElements() {
        Solution subject = new Solution();
        int[] input = {-5, 2, 3};
        int expected = 8;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        int expected = 0;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleElement() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 5;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testNegativeWithHighPositives() {
        Solution subject = new Solution();
        int[] input = {-2, 5, 5};
        int expected = 23;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeNegativeWithProfit() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        int expected = 12;
        Assertions.assertEquals(expected, subject.maxSatisfaction(input));
    }
}
