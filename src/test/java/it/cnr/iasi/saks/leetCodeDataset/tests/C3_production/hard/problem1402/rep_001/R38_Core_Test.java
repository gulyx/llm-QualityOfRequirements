package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R38_Core_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -4, -3};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testIncludeNegativeBeneficial() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, 1, 2};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMixedWithZero() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -4, -3, -2, 1, 2, 3};
        assertEquals(18, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllZero() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testNegativeThenPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {3, -5};
        assertEquals(3, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testOptimalSubsetNotAll() {
        Solution subject = new Solution();
        int[] satisfaction = {3, -1, 4};
        assertEquals(17, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testWithZerosAndNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 0, 0, 3};
        assertEquals(10, subject.maxSatisfaction(satisfaction));
    }
}
