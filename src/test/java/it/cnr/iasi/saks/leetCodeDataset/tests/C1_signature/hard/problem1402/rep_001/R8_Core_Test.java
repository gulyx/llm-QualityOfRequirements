package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R8_Core_Test {

    @Test
    public void testAllPositiveNumbers() {
        Solution subject = new Solution();
        int[] satisfaction = {3, 4, 5};
        assertEquals(26, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllNegativeNumbers() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -4, -3};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMixedWithSomeNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSinglePositiveElement() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSingleNegativeElement() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testIncludeOneNegativeElement() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -1, 2};
        assertEquals(3, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testZeroAndNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {0, -1};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testZeroAndPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 1};
        assertEquals(2, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMultipleZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testIncludeNegativeButBeneficial() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, 5, 6};
        assertEquals(25, subject.maxSatisfaction(satisfaction));
    }
}
