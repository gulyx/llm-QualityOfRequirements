package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R35_NonCore_Test {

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
    void testAllPositiveFourElements() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3, 4};
        int expected = 30;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositiveElement() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 5;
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
    void testNegativeWithTwoPositives() {
        Solution subject = new Solution();
        int[] input = {-1, 3, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAddNegativeButSumStillPositive() {
        Solution subject = new Solution();
        int[] input = {-2, 3, 3};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeOnlyHighest() {
        Solution subject = new Solution();
        int[] input = {-10, 5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeHighestAndOneNegative() {
        Solution subject = new Solution();
        int[] input = {-1, 5};
        int expected = 9;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
