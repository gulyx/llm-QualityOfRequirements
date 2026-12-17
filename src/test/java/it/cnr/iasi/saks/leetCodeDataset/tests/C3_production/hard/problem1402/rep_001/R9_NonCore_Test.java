package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R9_NonCore_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeBeneficial() {
        Solution subject = new Solution();
        int[] input = {-3, 1, 2, 3};
        int expected = 15;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testBreakOnNegative() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2, 3};
        int expected = 15;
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
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testZerosAndPositives() {
        Solution subject = new Solution();
        int[] input = {0, 2, 3};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeAllIncludingNegative() {
        Solution subject = new Solution();
        int[] input = {-5, 4, 5};
        int expected = 18;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAnotherMix() {
        Solution subject = new Solution();
        int[] input = {-2, -1, 5};
        int expected = 11;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
