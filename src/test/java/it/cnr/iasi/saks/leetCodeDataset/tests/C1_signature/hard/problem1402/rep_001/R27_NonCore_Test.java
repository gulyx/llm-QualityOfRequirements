package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R27_NonCore_Test {

    @Test
    public void testAllPositives() {
        Solution subject = new Solution();
        int[] satisfaction = {2, 3, 1};
        int expected = 10;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMixedValues() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 1, 3};
        int expected = 5;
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
    public void testSingleZero() {
        Solution subject = new Solution();
        int[] satisfaction = {0};
        int expected = 0;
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
    public void testSubsetOptimal() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 2, 3, 4};
        int expected = 16;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testLongerSubsetOptimal() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3, 4, -5};
        int expected = 20;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testTakeOnlyPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-4, -1, 2};
        int expected = 2;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testZeroAndNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }
}
