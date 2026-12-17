package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class R38_Core_Test {

    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testExample2() {
        Solution subject = new Solution();
        int[] satisfaction = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testExample3() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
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
    public void testTwoElementsNegativeAndPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 5};
        assertEquals(8, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testThreeElementsWithMix() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, -1, 3};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testFourElementsWithMix() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 2, 3, 4};
        assertEquals(24, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAnotherMix() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -1, 4, 5};
        assertEquals(27, subject.maxSatisfaction(satisfaction));
    }
}
