package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R8_NonCore_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        int expected = 1 * 1 + 2 * 2 + 3 * 3; // 14
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-1, -2, -3};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 1, 2, 3};
        int expected = 17;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testOnePositiveWithNegative() {
        Solution subject = new Solution();
        int[] input = {-5, 3};
        int expected = 3;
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
    public void testTakeLastTwo() {
        Solution subject = new Solution();
        int[] input = {-10, 1, 2};
        int expected = 1 * 1 + 2 * 2; // 5
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeAllIncludingNegatives() {
        Solution subject = new Solution();
        int[] input = {-4, -3, 5, 6};
        int expected = (-4) * 1 + (-3) * 2 + 5 * 3 + 6 * 4; // 29
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeEntireArrayExceptOneNegative() {
        Solution subject = new Solution();
        int[] input = {-2, -1, 3, 4, 5};
        int expected = 46;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeOneNegative() {
        Solution subject = new Solution();
        int[] input = {-3, -2, 4};
        int expected = 6;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
