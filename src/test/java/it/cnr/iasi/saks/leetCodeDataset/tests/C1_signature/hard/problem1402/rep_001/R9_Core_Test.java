package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R9_Core_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {3, 1, 2};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -2};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSomeNegativeIncluded() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 5};
        assertEquals(12, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testZerosAndPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 5};
        assertEquals(15, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testNegativeNotIncluded() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -1, 2};
        assertEquals(2, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMultipleNegativesAndPositives() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, -1, 3, 4};
        assertEquals(21, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testNegativeSumWorse() {
        Solution subject = new Solution();
        int[] satisfaction = {-4, 1, 2};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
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
    public void testMultipleNegativesWithZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 0, 0, 5};
        assertEquals(19, subject.maxSatisfaction(satisfaction));
    }
}
