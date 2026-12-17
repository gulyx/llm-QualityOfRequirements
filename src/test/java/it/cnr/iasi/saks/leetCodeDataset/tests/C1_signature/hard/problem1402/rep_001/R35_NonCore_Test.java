package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R35_NonCore_Test {

    @Test
    public void testExampleCase() {
        Solution subject = new Solution();
        int[] input = {-5, 2, 3};
        assertEquals(8, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllPositives() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegatives() {
        Solution subject = new Solution();
        int[] input = {-3, -2, -1};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-1, -2, 3};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeAllForHigherSum() {
        Solution subject = new Solution();
        int[] input = {-1, -1, 100};
        assertEquals(297, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testTwoElementsOneNegative() {
        Solution subject = new Solution();
        int[] input = {-5, 5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeTwoNotThree() {
        Solution subject = new Solution();
        int[] input = {-3, -2, 4};
        assertEquals(6, subject.maxSatisfaction(input));
    }
}
