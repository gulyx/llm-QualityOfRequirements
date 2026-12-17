package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class R38_Core_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(14, result);
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -4, -3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    public void testTwoPositives() {
        Solution subject = new Solution();
        int[] satisfaction = {2, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(8, result);
    }

    @Test
    public void testIncludeNegativeBeneficial() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    public void testIncludeNegativeNotBeneficial() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    public void testIncludeNegativeWithPositiveSum() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, 4};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(6, result);
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    public void testWithZerosAndPositives() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 2, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(13, result);
    }
}
