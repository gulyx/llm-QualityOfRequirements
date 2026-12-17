package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R12_NonCore_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testIncludeSomeNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, 2, 3};
        int expected = 10;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testWithZerosAndNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {0, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testComplexCase() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1, 0, 2, 4};
        int expected = 23;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testIncludeMoreElements() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 1, 2};
        int expected = 7;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testIncludeZeroAndPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 0, 5};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }
}
