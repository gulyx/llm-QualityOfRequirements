package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import static org.junit.jupiter.api.Assertions.*;

public class R5_NonCore_Test {
    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeBeneficial() {
        Solution subject = new Solution();
        int[] input = {5, 3, -1};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeNotBeneficial() {
        Solution subject = new Solution();
        int[] input = {2, -1};
        assertEquals(1, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {7};
        assertEquals(7, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-3};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeOnlyHighest() {
        Solution subject = new Solution();
        int[] input = {1, 2, -5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeMultipleElements() {
        Solution subject = new Solution();
        int[] input = {4, 5, -3};
        assertEquals(20, subject.maxSatisfaction(input));
    }
}
